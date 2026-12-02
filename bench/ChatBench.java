import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.net.Socket;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicLong;

/**
 * Load test for BookVerse's chat server (ChatServer on localhost:12345).
 * Connects MEMBERS clients and measures two things:
 *   latency     one member sends timestamped messages 2 ms apart; every other member records
 *               how long each one took to arrive (p50, p95, p99)
 *   throughput  every member sends PER_MEMBER messages at once; counts deliveries per second
 *               and checks that none were lost
 * Usage: java ChatBench [members=50] [latencyMessages=500] [perMember=400]
 * bench/chat-bench.sh builds the server, starts it and runs this three times.
 */
public class ChatBench {
    public static void main(String[] args) throws Exception {
        int members = args.length > 0 ? Integer.parseInt(args[0]) : 50;
        int latencyMessages = args.length > 1 ? Integer.parseInt(args[1]) : 500;
        int perMember = args.length > 2 ? Integer.parseInt(args[2]) : 400;

        List<Socket> sockets = new ArrayList<>();
        for (int i = 0; i < members; i++) sockets.add(new Socket("127.0.0.1", 12345));
        Thread.sleep(800); // let the server start a handler for every member

        // Latency
        List<Long> delays = Collections.synchronizedList(new ArrayList<>());
        CountDownLatch heard = new CountDownLatch(members - 1);
        List<BufferedReader> readers = new ArrayList<>();
        for (Socket s : sockets) readers.add(new BufferedReader(new InputStreamReader(s.getInputStream())));
        for (int i = 1; i < members; i++) {
            BufferedReader r = readers.get(i);
            new Thread(() -> {
                try {
                    int got = 0;
                    String line;
                    while (got < latencyMessages && (line = r.readLine()) != null) {
                        if (!line.startsWith("L ")) continue;
                        delays.add(System.nanoTime() - Long.parseLong(line.substring(2)));
                        got++;
                    }
                } catch (IOException ignored) {
                }
                heard.countDown();
            }).start();
        }
        PrintWriter sender = new PrintWriter(sockets.get(0).getOutputStream(), true);
        for (int k = 0; k < latencyMessages; k++) {
            sender.println("L " + System.nanoTime());
            Thread.sleep(2);
        }
        heard.await(30, TimeUnit.SECONDS);
        long[] d = delays.stream().mapToLong(Long::longValue).sorted().toArray();
        System.out.printf("latency     %d deliveries to %d members: p50 %.2f ms, p95 %.2f ms, p99 %.2f ms%n",
                d.length, members - 1, pct(d, 0.50), pct(d, 0.95), pct(d, 0.99));

        // Throughput. Each member also receives the sender's own leftover latency messages, so
        // only lines starting with "T" count.
        long expected = (long) members * perMember * members;
        AtomicLong received = new AtomicLong();
        CountDownLatch done = new CountDownLatch(members);
        for (int i = 0; i < members; i++) {
            BufferedReader r = readers.get(i);
            new Thread(() -> {
                try {
                    long mine = 0;
                    String line;
                    while (mine < (long) members * perMember && (line = r.readLine()) != null) {
                        if (line.startsWith("T")) { received.incrementAndGet(); mine++; }
                    }
                } catch (IOException ignored) {
                }
                done.countDown();
            }).start();
        }
        long t0 = System.nanoTime();
        for (int i = 0; i < members; i++) {
            PrintWriter w = new PrintWriter(new BufferedWriter(new OutputStreamWriter(sockets.get(i).getOutputStream())));
            new Thread(() -> {
                for (int k = 0; k < perMember; k++) w.println("T hello from a member");
                w.flush();
            }).start();
        }
        done.await(60, TimeUnit.SECONDS);
        double seconds = (System.nanoTime() - t0) / 1e9;
        System.out.printf("throughput  %,d of %,d deliveries in %.2f s: %,.0f deliveries/s, %,d lost%n",
                received.get(), expected, seconds, received.get() / seconds, expected - received.get());
        for (Socket s : sockets) s.close();
        System.exit(0);
    }

    private static double pct(long[] sorted, double p) {
        if (sorted.length == 0) return Double.NaN;
        return sorted[Math.min(sorted.length - 1, (int) (sorted.length * p))] / 1e6;
    }
}
