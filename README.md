<div align="center">

<img src="./.github/assets/readme/bookverse-logo.svg" alt="BookVerse" width="88" />

# BookVerse

**Library management, reimagined.**

A JavaFX desktop app that runs a small library end to end: catalogue, members,
issuing, returns, fines and a community chat. Everything is saved to plain-text
files, so there is nothing to install but Java.

![Java](https://img.shields.io/badge/Java-21-ed8b00?logo=openjdk&logoColor=white)
![JavaFX](https://img.shields.io/badge/JavaFX-21.0.6-0a74da)
![Gradle](https://img.shields.io/badge/Gradle-8.13-02303a?logo=gradle&logoColor=white)
![Storage](https://img.shields.io/badge/storage-plain%20text-555555)
![License](https://img.shields.io/badge/license-MIT-blue)

<a href="https://desktop-k2o54k0.tail3a969c.ts.net/run?repo=Kairo-2081/LibraryManager"><img src="https://img.shields.io/badge/%E2%96%B6%20Run%20it%20live-in%20your%20browser-ef476f?style=for-the-badge" alt="Run it live in your browser" /></a><br>
<sub>Opens the real app in your browser through <a href="https://github.com/Kairo-2081/LiveNiro">LiveNiro</a>: click <b>Try the demo library</b> to look around a full library, no account needed.<br>It runs on the author's own PC, so it is online only when that PC is.</sub>

[Screens](#screens) ·
[Flows](#flows) ·
[Architecture](#architecture) ·
[Get started](#getting-started)

<!-- liveniro:start -->
<table>
<tr>
<td width="50%" valign="top" align="center">
<img src=".liveniro/demo-01-welcome.gif" alt="1. Welcome, recorded by LiveNiro" width="100%"><br>
<b>1 · Welcome</b>
</td>
<td width="50%" valign="top" align="center">
<img src=".liveniro/demo-02-join-the-demo.gif" alt="2. Join the demo, recorded by LiveNiro" width="100%"><br>
<b>2 · Join the demo</b>
</td>
</tr>
<tr>
<td width="50%" valign="top" align="center">
<img src=".liveniro/demo-03-dashboard.gif" alt="3. Dashboard, recorded by LiveNiro" width="100%"><br>
<b>3 · Dashboard</b>
</td>
<td width="50%" valign="top" align="center">
<img src=".liveniro/demo-04-inventory.gif" alt="4. Inventory, recorded by LiveNiro" width="100%"><br>
<b>4 · Inventory</b>
</td>
</tr>
<tr>
<td width="50%" valign="top" align="center">
<img src=".liveniro/demo-05-members.gif" alt="5. Members, recorded by LiveNiro" width="100%"><br>
<b>5 · Members</b>
</td>
<td width="50%" valign="top" align="center">
<img src=".liveniro/demo-06-issue-a-book.gif" alt="6. Issue a book, recorded by LiveNiro" width="100%"><br>
<b>6 · Issue a book</b>
</td>
</tr>
<tr>
<td width="50%" valign="top" align="center">
<img src=".liveniro/demo-07-return-a-book.gif" alt="7. Return a book, recorded by LiveNiro" width="100%"><br>
<b>7 · Return a book</b>
</td>
<td width="50%" valign="top" align="center">
<img src=".liveniro/demo-08-community-chat.gif" alt="8. Community chat, recorded by LiveNiro" width="100%"><br>
<b>8 · Community chat</b>
</td>
</tr>
</table>
<p align="center">
  <a href=".liveniro/demo-tour.mp4"><b>▶ Watch the full walkthrough</b></a> (MP4 · 0:30 · chapters)
  <br><sub>Recorded automatically by <a href="https://github.com/Kairo-2081/LiveNiro">LiveNiro</a> on every push · <a href="https://desktop-k2o54k0.tail3a969c.ts.net/run?repo=Kairo-2081/LibraryManager"><b>▶ Run it live</b></a></sub>
</p>
<!-- liveniro:end -->

</div>

BookVerse covers the daily work of a small library. A librarian keeps the
catalogue and the member list, readers borrow up to three books at a time, and
late returns are fined at a fixed daily rate that stops growing once the book is
back. A built-in chat room lets members talk to each other. The whole thing is
about 1,400 lines of Java plus FXML views and one stylesheet.

## Contents

- [At a glance](#at-a-glance)
- [Screens](#screens)
- [Flows](#flows)
- [Features](#features)
- [Using the app](#using-the-app)
- [Data files](#data-files)
- [Architecture](#architecture)
- [Repository structure](#repository-structure)
- [Getting started](#getting-started)
- [Benchmarks](#benchmarks)
- [Target benchmarks](#target-benchmarks)
- [Built with](#built-with)
- [Known limitations](#known-limitations)
- [Contributing](#contributing)
- [License](#license)

## At a glance

| | |
| --- | --- |
| **What it is** | A desktop app built with Java 21, JavaFX 21.0.6 and Gradle 8.13 |
| **Storage** | Three plain-text files, `library_data.txt`, `members.txt` and `user_data.txt`; no database |
| **Borrowing rules** | At most 3 books out per member, and no new issue while the total due is above 1000 TK |
| **Fines** | 60 TK per overdue day; the fine freezes on return and can be paid in part or in full, never over |
| **Chat** | A socket chat server on port 12345 with one handler thread per client |
| **Try it** | **Try the demo library** on the welcome screen opens a full demo library (36 books, 12 members, loans, overdue books and fines) without an account |
| **Screens** | Welcome, dashboard, inventory, issue, return, members, chat and pop-ups for login, sign-up and cards |
| **Licence** | MIT |

## Screens

These are **layout previews rendered from the app's own FXML views and `style.css`**
with invented sample data, not JavaFX screenshots. A small script,
[`docs/tools/render_previews.py`](./docs/tools/render_previews.py), positions each FXML
node in HTML and maps the `-fx-*` styles to CSS, so you can regenerate them.
Fonts and small details differ from the real window, and the books, members and
numbers shown are made up.

<table>
<tr>
<td width="50%" valign="top">
<img src="./.github/assets/readme/bookverse-dashboard.jpg" alt="Dashboard with issue, return, fine, donation and due counters, book suggestions and the terms" width="100%" />
<p><b>Dashboard.</b> Counters for issues, returns, fines, donations and dues with progress bars, three suggestions and the library terms.</p>
</td>
<td width="50%" valign="top">
<img src="./.github/assets/readme/bookverse-inventory.jpg" alt="Inventory table of books with an add-book row underneath" width="100%" />
<p><b>Inventory.</b> The whole catalogue in one table, with a row underneath to add a book.</p>
</td>
</tr>
<tr>
<td width="50%" valign="top">
<img src="./.github/assets/readme/bookverse-issue.jpg" alt="Issue screen with filters, search boxes, the book list and an issue form" width="100%" />
<p><b>Issue.</b> Filter by author, title or availability, search, then issue a book against a due date.</p>
</td>
<td width="50%" valign="top">
<img src="./.github/assets/readme/bookverse-return.jpg" alt="Return screen with the issued books table and a due fines table with a pay button" width="100%" />
<p><b>Return and pay.</b> Return an issued book, and settle any fine from the table underneath.</p>
</td>
</tr>
<tr>
<td width="50%" valign="top">
<img src="./.github/assets/readme/bookverse-members.jpg" alt="Members table with a membership form and a See My Card button" width="100%" />
<p><b>Members.</b> The member list, a form to become a member and a button to view your card.</p>
</td>
<td width="50%" valign="top">
<img src="./.github/assets/readme/bookverse-welcome.jpg" alt="Welcome screen with log in and sign up buttons" width="100%" />
<p><b>Welcome.</b> The first screen: log in or sign up from here.</p>
</td>
</tr>
</table>

## Flows

### Issue and return

```mermaid
flowchart TD
    A([Reader picks a book and a due date]) --> B{Book available?}
    B -->|No| X1[Refused]
    B -->|Yes| C{3 or more books out?}
    C -->|Yes| X2[Denied: limit reached]
    C -->|No| D{Total due above 1000 TK?}
    D -->|Yes| X3[Denied: pay dues first]
    D -->|No| E[Book marked Issued<br/>due date saved]
    E --> F([Reader returns the book])
    F --> G{Returned after the due date?}
    G -->|No| H[Book Available again]
    G -->|Yes| I[Fine = overdue days x 60 TK<br/>frozen at return]
    I --> H
    I --> J[Reader pays in part or in full<br/>never above the fine]
```

### Moving around the app

```mermaid
flowchart LR
    W[Welcome] --> L[Log in pop-up]
    W --> S[Sign up pop-up]
    L --> D[Dashboard]
    S --> L
    D --> I[Inventory]
    D --> M[Members]
    D --> IS[Issue]
    D --> R[Return]
    D --> C[Community chat]
    M --> P[Membership card]
```

### The fine, in one line

A book is overdue for `today - due date` days, and each day costs 60 TK. When the
book is returned the amount is stored, so it stops growing, and it is then paid
down from the Return screen.

## Features

- **Accounts**: sign up and log in with an email and password from pop-up dialogs.
- **Dashboard**: progress bars for books issued, dues paid and fines.
- **Inventory**: browse the catalogue, sort it by author, title or availability, and add new books.
- **Issuing**: search by book name or author and pick a due date. A member can have at most 3 books out at once, and issuing is refused while their total due is above 1000 TK.
- **Returns and fines**: overdue books are fined 60 TK per day. A fine stops growing once the book is returned, and it can then be paid in full or in part, but never overpaid.
- **Members**: a member list, a "Become a member" form (name, profession, contact) and a "My Profile Card" view.
- **Community chat**: a socket-based chat room backed by a small chat server.
- **Plain-text storage**: books, members and accounts are saved to `.txt` files in the project folder.

## Using the app

**Just want to look around?** Click **Try the demo library** on the welcome screen. You are
signed in as *Demo Reader* in a library that is already busy, with books out
with other members, some of them late, and fines waiting to be paid. You hold
two books:

| Book | ID | Try |
| --- | --- | --- |
| Atomic Habits | `B101` | Due in 10 days: return it with no fine |
| Sapiens | `B102` | Overdue: return it and watch the fine freeze at 60 TK a day |
| 1984 | `B103` | Already returned late: pay its 120 TK fine on the Return screen |

Free books to issue start at `B115` (The Hobbit). The demo has its own data files
in `bookverse-demo/`, created fresh every time you open the demo library, so you can't
break anything and your real data is never touched.

To use it for real:

1. Start the app (see [Getting started](#getting-started)) and sign up with an email and password, then log in.
2. Use **Become a member** to create your member profile.
3. In **Inventory**, add books or sort the catalogue.
4. In **Issue**, find a book, choose a due date and issue it.
5. In **Return**, return the book. If it was overdue, the fine is now fixed and can be paid from the same screen.
6. Open the **Dashboard** to see your issues, dues and fines at a glance.

## Data files

The app reads and writes three comma-separated files in the folder it is started from. Fields are split on commas, so a value cannot contain a comma.

| File | One line per | Fields |
| --- | --- | --- |
| `library_data.txt` | book | `id,title,author,status,totalIssues,issueDate,dueDate,fine,issuedTo` |
| `members.txt` | member | `name,profession,issues,contact,mail,fine,freq,blockStatus,totalPaid,totalDue,finedCount,paymentHistory` |
| `user_data.txt` | account | `email,password` |

Rules for the book file: `status` is `Available` or `Issued`, dates are `yyyy-MM-dd` or `none`, and `issuedTo` holds the member's email or `none`.

Example book lines:

```text
101,Dune,Frank Herbert,Available,0,none,none,0.0,none
102,Emma,Jane Austen,Issued,3,2026-04-08,2026-04-14,0.0,jane@example.com
```

The data files in the repository hold a few sample records. **The demo library** never
reads or writes them: it creates its own copies in `bookverse-demo/` (ignored by
Git), resets them on every click, and the app uses them until it closes. Passwords in `user_data.txt` are plain text.

### How the three files relate

```mermaid
erDiagram
    ACCOUNT {
        string email
        string password
    }
    MEMBER {
        string name
        string profession
        string contact
        string mail
        int issues
        double totalDue
        double totalPaid
    }
    BOOK {
        string id
        string title
        string author
        string status
        string issueDate
        string dueDate
        double fine
        string issuedTo
    }
    ACCOUNT ||--o| MEMBER : "same email"
    MEMBER ||--o{ BOOK : "issuedTo = mail"
```

Nothing enforces these links in the files themselves; the app matches records by
the email address.

## Architecture

```mermaid
flowchart LR
    subgraph Client[Desktop app]
        UI[FXML views and style.css] --> HC[HelloController<br/>screens, login, issue, return, fines]
        HC --> Models[Book and Member models]
        UI --> CC[ChatController]
    end
    Models <-->|read and write| Files[(library_data.txt<br/>members.txt<br/>user_data.txt)]
    CC <-->|TCP socket, port 12345| CS[ChatServer]
    CS --> H1[ClientHandler per client]
```

| Part | Role |
| --- | --- |
| `HelloApplication` / `Launcher` | JavaFX entry point (`Launcher` is the plain `main` for packaged runs) |
| `HelloController` | Every main screen, login and sign-up, issuing, returning and fines |
| `Book`, `Member` | Data models that read and write their own lines |
| `ChatServer`, `ClientHandler` | Standalone socket server that fans messages out to connected clients |
| `ChatController`, `ChatService` | The chat client inside the app |

## Repository structure

```text
.
├── src/main/java/com/example/librarymanager/
│   ├── HelloApplication.java    JavaFX application (the Gradle `run` main class)
│   ├── Launcher.java            Plain `main` that launches HelloApplication
│   ├── HelloController.java     Screens, login, issue/return, fines, file handling
│   ├── Book.java, Member.java   Data models
│   ├── ChatServer.java          Standalone chat server (port 12345)
│   └── ChatController.java, ChatService.java, ClientHandler.java   Chat client and server plumbing
├── src/main/resources/com/example/librarymanager/   FXML views, stylesheet and icons
├── library_data.txt             Book catalogue
├── members.txt                  Member profiles
├── user_data.txt                Login accounts
├── build.gradle.kts             Gradle build (Kotlin DSL)
├── gradlew, gradlew.bat         Gradle wrapper
├── bench/                       Chat server load test (see Benchmarks)
└── docs/tools/render_previews.py  Regenerates the layout previews from the FXML
```

## Getting started

### Prerequisites

- JDK 21. The Gradle build requests a Java 21 toolchain.
- An internet connection on the first run, so Gradle can download itself (8.13), JavaFX 21.0.6 and the libraries.

### Install and run

```bash
git clone https://github.com/Kairo-2081/LibraryManager.git
cd LibraryManager
```

On macOS or Linux:

```bash
chmod +x gradlew
./gradlew run
```

On Windows:

```cmd
gradlew.bat run
```

Start the app from the repository root. The data files are opened by relative path, so a different working directory means the app reads and creates its files somewhere else.

### Community chat

The chat client connects to `localhost:12345`, so start the chat server first. It uses only the JDK, so you can run it straight from the compiled classes:

```bash
./gradlew classes
java -cp build/classes/java/main com.example.librarymanager.ChatServer
```

It prints `Chat Server started on port 12345`. Then launch the app as above. To chat across machines, change the host in `ChatController.java`.

## Benchmarks

How the chat room holds up under load, measured with the chat server exactly as it ships
(`ChatServer.java` and `ClientHandler.java`) and the load test in [`bench/`](bench/).

| What | Result, 50 members connected |
| --- | --- |
| Time for a message to reach the other 49 members | **0.27–0.34 ms** median, 0.75–2.7 ms at p95 |
| Messages delivered per second, everyone sending at once | **548,000–597,000** |
| Messages lost out of 1,000,000 deliveries | **0** in every run |

Measured on 2 December 2026, three runs on a 2-thread Intel Xeon at 2.3 GHz with OpenJDK 21,
over loopback (client and server on one machine), so the numbers show the server's own cost, not a
network's. The slowest message in a run (p99) was 1.9–11 ms; the worst of those came from the
first run, while the JVM was still warming up.

### Run it yourself

```bash
./bench/chat-bench.sh                     # 50 members, 3 runs
MEMBERS=100 RUNS=5 ./bench/chat-bench.sh  # more members, more runs
```

It needs only a JDK (17 or newer), not Gradle or JavaFX: it compiles the two server classes and
the load test, starts the server on port 12345 and stops it afterwards. Close any chat server you
already have running first.

## Target benchmarks

Where the numbers should go next, and how. The chat rows are measured with `./bench/chat-bench.sh`
on the same kind of machine as [Benchmarks](#benchmarks).

| Metric | Now | Target | How to get there |
| --- | --- | --- | --- |
| Chat deliveries per second, 50 members | 548k–597k | **1,000,000** | `ClientHandler` sends each message through a `PrintWriter` with auto-flush on, so every delivery to every member is its own system call. `ChatServer.broadcast` also holds one lock while it writes to all members. Give each member an outgoing queue drained by its own thread, flushing once per batch, and have `broadcast` copy the member list (`CopyOnWriteArraySet`) instead of locking it. |
| Slowest message (p99), 50 members | 1.9–11 ms | **under 2 ms in every run** | The same change: today one slow member holds up the whole broadcast. Warm up the JVM before measuring, so the first run doesn't count start-up. |
| Members on one server | 50 tested | **1,000 at under 1 ms median** | One platform thread per member is fine for 50, but not for 1,000. Run handlers on Java 21 virtual threads (`Thread.ofVirtual().start(handler)`), then rerun with `MEMBERS=1000 ./bench/chat-bench.sh`. |
| Errors when someone joins mid-conversation | Possible | **0** | A new member is added to the broadcast list before its `out` writer exists, so a message arriving in that moment throws a `NullPointerException`. Nothing catches it, so it ends the *sender's* thread. Create the writer in the constructor, before the member is added, and add a test that joins members while messages are flowing. |
| App start to the login window | Not measured | **under 2 s** | `module-info.java` requires seven libraries the code never uses: FXGL (a full game engine), TilesFX, ControlsFX, FormsFX, ValidatorFX, BootstrapFX and Ikonli. Removing them and their Gradle dependencies shrinks what loads at start-up. Add a start-up timing to `bench/` first, so the before and after are both measured. |

## Built with

- **Java 21** and **JavaFX 21.0.6** (controls, FXML, web, swing, media).
- **Gradle 8.13** (wrapper) with the Java module, OpenJFX and jlink plugins. A `jlink` runtime image is configured.
- **Libraries**: ControlsFX, FormsFX, ValidatorFX, Ikonli, BootstrapFX, TilesFX and FXGL.
- **Plain-text files** for storage and plain Java sockets for chat.

## Known limitations

- Passwords are saved and compared in plain text. Do not reuse a real password.
- There is no separate admin role; every logged-in user sees the same screens.
- The chat server must be started by hand, and the chat client always connects to `localhost`.
- The project has no automated tests.
- Data files are plain text without locking, so run only one copy of the app against a folder.
- The screen previews in this README are renders of the FXML layouts with sample data, not captures of a running window.

## Contributing

Contributions, issues and feature requests are welcome on the [Issues page](https://github.com/Kairo-2081/LibraryManager/issues).

1. Fork the project.
2. Create a feature branch: `git checkout -b feature/short-name`
3. Commit your changes with a clear message.
4. Push the branch: `git push origin feature/short-name`
5. Open a pull request.

## License

Released under the [MIT License](./LICENSE).
