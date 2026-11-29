package com.example.librarymanager;

import java.io.File;
import java.io.IOException;
import java.io.PrintWriter;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/**
 * "Try the demo library": a full library to explore without signing up.
 *
 * The demo never touches the real data files. It writes its own copies into bookverse-demo/,
 * fresh every time it is opened (so every visitor starts from the same state), and the app reads
 * and writes there until it closes. Dates are relative to today, so due and overdue books
 * always look right.
 */
public final class DemoData {

    public static final String DEMO_EMAIL = "demo@bookverse.app";
    public static final String DEMO_PASSWORD = "demo";
    private static final String DIR = "bookverse-demo";

    private static boolean active = false;

    private DemoData() {}

    /** The data file to use: the demo copy while the demo is on, otherwise the real one. */
    public static String file(String name) {
        return active ? DIR + File.separator + name : name;
    }

    public static boolean isActive() {
        return active;
    }

    /** Writes a fresh demo library and switches the app to it. */
    public static void start() throws IOException {
        File dir = new File(DIR);
        if (!dir.isDirectory() && !dir.mkdirs()) throw new IOException("Cannot create " + DIR);
        LocalDate today = LocalDate.now();

        // id, title, author, status, lifetime issues, issue date, due date, fine, issued to
        List<String> books = new ArrayList<>();
        // The demo reader: one book on time, one overdue (return it to see the fine), one fine to pay.
        books.add(book("B101", "Atomic Habits", "James Clear", 14, today.minusDays(4), today.plusDays(10), 0, DEMO_EMAIL));
        books.add(book("B102", "Sapiens", "Yuval Noah Harari", 11, today.minusDays(17), today.minusDays(3), 0, DEMO_EMAIL));
        books.add(returnedWithFine("B103", "1984", "George Orwell", 19, 120, DEMO_EMAIL));
        // Out with other members, some of them late.
        books.add(book("B104", "The Alchemist", "Paulo Coelho", 23, today.minusDays(6), today.plusDays(8), 0, "nusrat@bookverse.app"));
        books.add(book("B105", "To Kill a Mockingbird", "Harper Lee", 17, today.minusDays(20), today.minusDays(6), 0, "arif@bookverse.app"));
        books.add(book("B106", "It Ends with Us", "Colleen Hoover", 21, today.minusDays(2), today.plusDays(12), 0, "tasnia@bookverse.app"));
        books.add(book("B107", "The Great Gatsby", "F. Scott Fitzgerald", 9, today.minusDays(9), today.plusDays(5), 0, "rafi@bookverse.app"));
        books.add(book("B108", "Harry Potter and the Philosopher's Stone", "J. K. Rowling", 26, today.minusDays(15), today.minusDays(1), 0, "mim@bookverse.app"));
        books.add(book("B109", "Pather Panchali", "Bibhutibhushan Bandyopadhyay", 8, today.minusDays(3), today.plusDays(11), 0, "sakib@bookverse.app"));
        books.add(book("B110", "Clean Code", "Robert C. Martin", 12, today.minusDays(12), today.plusDays(2), 0, "farhan@bookverse.app"));
        books.add(book("B111", "Introduction to Algorithms", "Cormen et al.", 15, today.minusDays(25), today.minusDays(11), 0, "nabila@bookverse.app"));
        books.add(book("B112", "The Psychology of Money", "Morgan Housel", 10, today.minusDays(1), today.plusDays(13), 0, "arif@bookverse.app"));
        books.add(returnedWithFine("B113", "Pride and Prejudice", "Jane Austen", 13, 240, "rafi@bookverse.app"));
        books.add(returnedWithFine("B114", "Deep Work", "Cal Newport", 7, 60, "mim@bookverse.app"));
        // On the shelf, ready to issue.
        String[][] shelf = {
                {"B115", "The Hobbit", "J. R. R. Tolkien", "18"},
                {"B116", "Gitanjali", "Rabindranath Tagore", "12"},
                {"B117", "Debi", "Humayun Ahmed", "16"},
                {"B118", "Himu", "Humayun Ahmed", "14"},
                {"B119", "Feluda Samagra", "Satyajit Ray", "11"},
                {"B120", "Brave New World", "Aldous Huxley", "6"},
                {"B121", "The Kite Runner", "Khaled Hosseini", "13"},
                {"B122", "A Brief History of Time", "Stephen Hawking", "9"},
                {"B123", "The Catcher in the Rye", "J. D. Salinger", "5"},
                {"B124", "Thinking Fast and Slow", "Daniel Kahneman", "8"},
                {"B125", "Inferno", "Dan Brown", "10"},
                {"B126", "The Da Vinci Code", "Dan Brown", "15"},
                {"B127", "The Pragmatic Programmer", "Hunt and Thomas", "7"},
                {"B128", "Head First Java", "Sierra and Bates", "12"},
                {"B129", "The Little Prince", "Antoine de Saint-Exupery", "9"},
                {"B130", "Animal Farm", "George Orwell", "11"},
                {"B131", "Rich Dad Poor Dad", "Robert Kiyosaki", "8"},
                {"B132", "Man's Search for Meaning", "Viktor Frankl", "10"},
                {"B133", "Shesher Kobita", "Rabindranath Tagore", "6"},
                {"B134", "Lord of the Flies", "William Golding", "4"},
                {"B135", "The Book Thief", "Markus Zusak", "7"},
                {"B136", "Ikigai", "Garcia and Miralles", "9"},
        };
        for (String[] s : shelf) books.add(book(s[0], s[1], s[2], Integer.parseInt(s[3]), null, null, 0, "none"));

        // name, profession, lifetime issues, contact, mail, fine, returns, blocked, paid, due, times fined, history
        List<String> members = List.of(
                member("Demo Reader", "student", 9, "01700000000", DEMO_EMAIL, 7, 240, 120, 2),
                member("Nusrat Jahan", "student", 14, "01711234567", "nusrat@bookverse.app", 13, 0, 0, 0),
                member("Arif Hossain", "teacher", 11, "01819876543", "arif@bookverse.app", 9, 180, 0, 1),
                member("Tasnia Rahman", "student", 8, "01912345678", "tasnia@bookverse.app", 7, 0, 0, 0),
                member("Rafi Ahmed", "engineer", 12, "01556789012", "rafi@bookverse.app", 11, 120, 240, 2),
                member("Mim Akter", "student", 16, "01623456789", "mim@bookverse.app", 15, 300, 60, 3),
                member("Sakib Khan", "researcher", 6, "01734567890", "sakib@bookverse.app", 5, 0, 0, 0),
                member("Farhan Kabir", "student", 10, "01845678901", "farhan@bookverse.app", 9, 60, 0, 1),
                member("Nabila Islam", "librarian", 13, "01956789012", "nabila@bookverse.app", 12, 0, 0, 0),
                member("Tanvir Alam", "student", 5, "01567890123", "tanvir@bookverse.app", 5, 0, 0, 0),
                member("Sadia Chowdhury", "doctor", 7, "01678901234", "sadia@bookverse.app", 7, 120, 0, 1),
                member("Imran Hasan", "student", 4, "01789012345", "imran@bookverse.app", 4, 0, 0, 0));

        write(new File(dir, "library_data.txt"), books);
        write(new File(dir, "members.txt"), members);
        write(new File(dir, "user_data.txt"), List.of(DEMO_EMAIL + "," + DEMO_PASSWORD));
        active = true;
    }

    private static String book(String id, String title, String author, int issues,
                               LocalDate issued, LocalDate due, double fine, String to) {
        String status = issued == null ? "Available" : "Issued";
        return String.join(",", id, title, author, status, String.valueOf(issues),
                issued == null ? "none" : issued.toString(), due == null ? "none" : due.toString(),
                String.valueOf(fine), to);
    }

    /** A book that came back late: on the shelf again, its fine still waiting to be paid. */
    private static String returnedWithFine(String id, String title, String author, int issues, double fine, String to) {
        return book(id, title, author, issues, null, null, fine, to);
    }

    private static String member(String name, String profession, int issues, String contact, String mail,
                                 int returns, double paid, double due, int timesFined) {
        return String.join(",", name, profession, String.valueOf(issues), contact, mail, "0.0",
                String.valueOf(returns), "none", String.valueOf((double) paid), String.valueOf((double) due),
                String.valueOf(timesFined), "none");
    }

    private static void write(File f, List<String> lines) throws IOException {
        try (PrintWriter w = new PrintWriter(f, "UTF-8")) {
            for (String line : lines) w.println(line);
        }
    }
}
