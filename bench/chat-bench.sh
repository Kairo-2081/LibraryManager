#!/usr/bin/env bash
# Builds the chat server exactly as it ships (no JavaFX needed), starts it on port 12345,
# and runs ChatBench three times with 50 members.
#
#   ./bench/chat-bench.sh             # 50 members, 3 runs
#   MEMBERS=100 RUNS=5 ./bench/chat-bench.sh
#
# Needs a JDK (javac and java, 17 or newer). Stop any chat server already on port 12345 first.
set -euo pipefail
cd "$(dirname "$0")/.."

MEMBERS="${MEMBERS:-50}"
RUNS="${RUNS:-3}"
OUT="$(mktemp -d)"
trap '[ -n "${SERVER:-}" ] && kill "$SERVER" 2>/dev/null; rm -rf "$OUT"' EXIT

SRC=src/main/java/com/example/librarymanager
javac -d "$OUT" "$SRC/ChatServer.java" "$SRC/ClientHandler.java" bench/ChatBench.java

java -cp "$OUT" com.example.librarymanager.ChatServer >/dev/null 2>&1 &
SERVER=$!
for _ in $(seq 1 50); do (exec 3<>/dev/tcp/127.0.0.1/12345) 2>/dev/null && break; sleep 0.1; done

echo "BookVerse chat server, $MEMBERS members, $RUNS runs"
echo "Java: $(java -version 2>&1 | grep -m1 -i version)"
echo "CPU: $(sed -n 's/^model name\s*: //p' /proc/cpuinfo 2>/dev/null | head -1) ($(nproc 2>/dev/null) threads)"
for i in $(seq 1 "$RUNS"); do
  echo "run $i"
  java -cp "$OUT" ChatBench "$MEMBERS" 2>&1 | grep -E '^(latency|throughput)' | sed 's/^/  /'
done
