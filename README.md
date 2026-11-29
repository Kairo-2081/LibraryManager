<div align="center">

<img src="./.github/assets/readme/bookverse-logo.svg" alt="BookVerse" width="88" />

# BookVerse

**A small library, kept well.**

A JavaFX desktop app that runs a small library end to end: the catalogue, members,
lending, returns, fines and a reader chat. Everything is saved to plain-text files,
so there is nothing to install but Java.

![Java](https://img.shields.io/badge/Java-21-E8A93B?labelColor=151F37&logo=openjdk&logoColor=white)
![JavaFX](https://img.shields.io/badge/JavaFX-21.0.6-2BB3A3?labelColor=151F37)
![Gradle](https://img.shields.io/badge/Gradle-8.13-A574EB?labelColor=151F37&logo=gradle&logoColor=white)
![Storage](https://img.shields.io/badge/storage-plain%20text-EF6F5E?labelColor=151F37)
![License](https://img.shields.io/badge/license-MIT-5B93F2?labelColor=151F37)

<a href="https://desktop-k2o54k0.tail3a969c.ts.net/run?repo=Kairo-2081/LibraryManager"><img src="https://img.shields.io/badge/%E2%96%B6%20Run%20it%20live-in%20your%20browser-EF6F5E?style=for-the-badge&labelColor=151F37" alt="Run it live in your browser" /></a><br>
<sub>Opens the real app in your browser through <a href="https://github.com/Kairo-2081/LiveNiro">LiveNiro</a>. Click <b>Try the demo library</b> to look around a full library, no account needed.<br>It runs on the author's own PC, so it is online only when that PC is.</sub>

[See it run](#see-it-run) ·
[Screens](#screens) ·
[Design](#the-bookshelf-design) ·
[Get started](#getting-started)

<br>

<img src="./.github/assets/readme/bookverse-hero.jpg" alt="The BookVerse welcome screen with a drawn bookshelf, and the dashboard with its sidebar of coloured book spines" width="100%" />

</div>

BookVerse covers the daily work of a small library. A librarian keeps the
catalogue and the member list, readers borrow up to three books at a time, and
late returns are fined at a fixed daily rate that stops growing once the book is
back. Members can talk to each other in a built-in chat room. The whole app is
about 1,700 lines of Java, plus FXML views and one stylesheet.

## Contents

- [At a glance](#at-a-glance)
- [See it run](#see-it-run)
- [Screens](#screens)
- [The bookshelf design](#the-bookshelf-design)
- [What each section does](#what-each-section-does)
- [Flows](#flows)
- [Using the app](#using-the-app)
- [Data files](#data-files)
- [Architecture](#architecture)
- [Repository structure](#repository-structure)
- [Getting started](#getting-started)
- [Built with](#built-with)
- [Known limitations](#known-limitations)
- [Contributing](#contributing)
- [License](#license)

## At a glance

| | |
| --- | --- |
| **What it is** | A desktop app built with Java 21, JavaFX 21.0.6 and Gradle 8.13 |
| **Try it** | **Try the demo library** on the welcome screen opens a busy library (36 books, 12 members, loans, overdue books and fines) without an account |
| **Borrowing rules** | At most 3 books out per member, and no new loan while the total due is above 1000 TK |
| **Fines** | 60 TK per overdue day. The fine freezes on return and can be paid in part or in full, never over |
| **Storage** | Three plain-text files, `library_data.txt`, `members.txt` and `user_data.txt`; no database |
| **Chat** | A socket chat server on port 12345 with one handler thread per client |
| **Look** | A dark bookshelf theme: a colour per section, serif titles, fonts bundled with the app |
| **Licence** | MIT |

## See it run

Every push to `master` re-records this tour with
[LiveNiro](https://github.com/Kairo-2081/LiveNiro): it starts the app on a virtual
screen, opens the demo library, visits each page, returns an overdue book and
chats with another member. Want to click around yourself? Use **Run it live** above.

<div align="center">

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

## Screens

Captured from the running app with the demo library.

<table>
<tr>
<td width="50%" valign="top">
<img src="./.github/assets/readme/bookverse-dashboard.jpg" alt="Dashboard with issue, return, fine, donation and due counters, book suggestions and the house rules" width="100%" />
<p><b>Dashboard.</b> Today's issues, returns, fines, donations and dues, with your own share under each; three books worth a read and the house rules.</p>
</td>
<td width="50%" valign="top">
<img src="./.github/assets/readme/bookverse-inventory.jpg" alt="Inventory table of books with coloured status tags and an add-book row underneath" width="100%" />
<p><b>Inventory.</b> The whole catalogue in one table, each status shown as a tag, with a row underneath to add a book.</p>
</td>
</tr>
<tr>
<td width="50%" valign="top">
<img src="./.github/assets/readme/bookverse-issue.jpg" alt="Issue screen with sort chips, search boxes, the book list and a lend form" width="100%" />
<p><b>Issue.</b> Sort by author, title or availability, search, then lend a book until a due date.</p>
</td>
<td width="50%" valign="top">
<img src="./.github/assets/readme/bookverse-return.jpg" alt="Return screen with the books on loan, days left or overdue, and a fines table with a pay button" width="100%" />
<p><b>Return.</b> Your loans with days left or days overdue. Return a book, then settle any fine from the table underneath.</p>
</td>
</tr>
<tr>
<td width="50%" valign="top">
<img src="./.github/assets/readme/bookverse-members.jpg" alt="Members table with a membership form and a Show my card button" width="100%" />
<p><b>Members.</b> Everyone with a library card, a form to become a member, and your own card.</p>
</td>
<td width="50%" valign="top">
<img src="./.github/assets/readme/bookverse-welcome.jpg" alt="Welcome screen with a drawn bookshelf, log in, create account and try the demo library" width="100%" />
<p><b>Welcome.</b> Log in, create an account, or open the demo library without one.</p>
</td>
</tr>
</table>

## The bookshelf design

<img src="./.github/assets/readme/bookverse-palette.svg" alt="The five section colours as book spines on a shelf: Dashboard ochre, Inventory teal, Members plum, Issue coral, Return cobalt; plus the navy neutrals" width="100%" />

The interface is built around one idea: a library is a room full of shelves.

- **The sidebar is a pile of books.** Each section is a coloured spine with two gilt
  bands, and the spines are different lengths, like real books. The page you are on is
  pulled half out of the pile.
- **A section's colour follows you in.** On the Members page, the main buttons, focus
  rings, progress bars and the selected table row are all plum. On Issue they turn coral.
- **Cards and dialogs have a spine too.** Stat cards, the library card and every message
  box carry a strip of colour on one edge.
- **Two typefaces, both bundled.** Page titles and big numbers are set in
  [Instrument Serif](https://github.com/Instrument/instrument-serif); everything else
  is in [IBM Plex Sans](https://github.com/IBM/plex). Both are under the SIL Open Font
  License, ship inside the app and load at start-up (`Fonts.java`), so the app looks
  the same on every machine.
- **Tables read like a shelf list.** A quiet header, thin row rules, and status as
  a tag: <code>Available</code> teal, <code>Issued</code> ochre, days remaining
  cobalt, overdue coral (`StatusCell.java`).

All of it lives in one stylesheet,
[`style.css`](./src/main/resources/com/example/librarymanager/style.css), which
starts with the colour tokens.

## What each section does

| | Section | What you can do |
| --- | --- | --- |
| 🟧 | **Dashboard** | Today's issues, returns, fines, donations and dues, with your own numbers under each. Three suggested books and the house rules. Open the reader chat from here. |
| 🟩 | **Inventory** | Browse the full catalogue and add new books. |
| 🟪 | **Members** | See every member, become one (name, profession, email, contact), and open your library card. |
| 🟥 | **Issue** | Sort by author, title or availability, search by title or author, and lend a book until a due date. Refused when the book is out, you already have 3 books, or you owe more than 1000 TK. |
| 🟦 | **Return** | Return a book. If it is late, the fine (60 TK a day) is fixed at that moment, and you can pay it in part or in full, never more than you owe. |

Also: sign up and log in from pop-ups, an **Account** menu on every page (your
card, log out), and a **reader chat** where members talk in real time through a small
socket server.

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
    W[Welcome] --> T[Try the demo library]
    W --> L[Log in pop-up]
    W --> S[Create account pop-up]
    S --> L
    T --> D[Dashboard]
    L --> D
    D <--> I[Inventory]
    D <--> M[Members]
    D <--> IS[Issue]
    D <--> R[Return]
    D --> C[Reader chat]
    M --> P[Library card]
    D -. Account menu .-> P
    D -. Account menu .-> W
```

### The fine, in one line

A book is overdue for `today - due date` days, and each day costs 60 TK. When the
book is returned the amount is stored, so it stops growing, and it is then paid
down from the Return screen.

## Using the app

**Just want to look around?** Click **Try the demo library** on the welcome screen. You are
signed in as *Demo Reader* in a library that is already busy: books are out with
other members, some of them late, and fines are waiting to be paid. You hold
two books:

| Book | ID | Try |
| --- | --- | --- |
| Atomic Habits | `B101` | Due in 10 days: return it with no fine |
| Sapiens | `B102` | Overdue: return it and watch the fine freeze at 60 TK a day |
| 1984 | `B103` | Already returned late: pay its 120 TK fine on the Return screen |

Free books to lend start at `B115` (The Hobbit). The demo has its own data files
in `bookverse-demo/`, created fresh every time you open the demo library, so you can't
break anything and your real data is never touched.

To use it for real:

1. Start the app (see [Getting started](#getting-started)), create an account, then log in.
2. On **Members**, use **Become a member** to create your member profile.
3. On **Inventory**, add books.
4. On **Issue**, find a book, choose a due date and lend it.
5. On **Return**, return the book. If it was overdue, the fine is now fixed and can be paid from the same screen.
6. The **Dashboard** shows your issues, dues and fines at a glance.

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
        UI[FXML views<br/>style.css and bundled fonts] --> HC[HelloController<br/>screens, login, issue, return, fines]
        HC --> Models[Book and Member models]
        HC --> Demo[DemoData<br/>fresh demo library]
        UI --> CC[ChatController]
    end
    Models <-->|read and write| Files[(library_data.txt<br/>members.txt<br/>user_data.txt)]
    Demo -->|writes its own copies| DemoFiles[(bookverse-demo/)]
    CC <-->|TCP socket, port 12345| CS[ChatServer]
    CS --> H1[ClientHandler per client]
```

| Part | Role |
| --- | --- |
| `HelloApplication` / `Launcher` | JavaFX entry point (`Launcher` is the plain `main` for packaged runs). Loads the fonts, then the welcome screen |
| `HelloController` | Every main screen, login and sign-up, issuing, returning, fines and the themed dialogs |
| `DemoData` | Writes a fresh demo library to `bookverse-demo/` and points the app at it |
| `Book`, `Member` | Data models that read and write their own lines |
| `Fonts`, `StatusCell` | Load the bundled typefaces; draw the status tags in tables |
| `ChatServer`, `ClientHandler` | Standalone socket server that fans messages out to connected clients |
| `ChatController`, `ChatService` | The chat client inside the app |

## Repository structure

```text
.
├── src/main/java/com/example/librarymanager/
│   ├── HelloApplication.java    JavaFX application (the Gradle `run` main class)
│   ├── Launcher.java            Plain `main` that launches HelloApplication
│   ├── HelloController.java     Screens, login, issue/return, fines, file handling
│   ├── DemoData.java            The demo library behind "Try the demo library"
│   ├── Book.java, Member.java   Data models
│   ├── Fonts.java, StatusCell.java   Bundled fonts and the status tags in tables
│   ├── ChatServer.java          Standalone chat server (port 12345)
│   └── ChatController.java, ChatService.java, ClientHandler.java   Chat client and server plumbing
├── src/main/resources/com/example/librarymanager/
│   ├── *.fxml                   One view per screen, pop-up and card
│   ├── style.css                The bookshelf theme
│   ├── fonts/                   Instrument Serif and IBM Plex Sans, with their licences
│   └── icons/                   Book covers and images
├── .github/workflows/liveniro.yml   Re-records the tour at the top of this README
├── library_data.txt             Book catalogue
├── members.txt                  Member profiles
├── user_data.txt                Login accounts
├── build.gradle.kts             Gradle build (Kotlin DSL)
└── gradlew, gradlew.bat         Gradle wrapper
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

### Reader chat

The chat client connects to `localhost:12345`, so start the chat server first. It uses only the JDK, so you can run it straight from the compiled classes:

```bash
./gradlew classes
java -cp build/classes/java/main com.example.librarymanager.ChatServer
```

It prints `Chat Server started on port 12345`. Then launch the app as above. To chat across machines, change the host in `ChatController.java`.

## Built with

- **Java 21** and **JavaFX 21.0.6** (controls, FXML, web, swing, media).
- **Gradle 8.13** (wrapper) with the Java module, OpenJFX and jlink plugins. A `jlink` runtime image is configured.
- **Libraries**: ControlsFX, FormsFX, ValidatorFX, Ikonli, BootstrapFX, TilesFX and FXGL.
- **Fonts**: Instrument Serif and IBM Plex Sans, both under the SIL Open Font License.
- **Plain-text files** for storage and plain Java sockets for chat.
- **[LiveNiro](https://github.com/Kairo-2081/LiveNiro)** for the recorded tour and the Run it live link.

## Known limitations

- Passwords are saved and compared in plain text. Do not reuse a real password.
- There is no separate admin role; every logged-in user sees the same screens.
- The chat server must be started by hand, and the chat client always connects to `localhost`.
- The window has a fixed size (936 × 558): screens are laid out at fixed positions, so they do not stretch.
- The project has no automated tests.
- Data files are plain text without locking, so run only one copy of the app against a folder.

## Contributing

Contributions, issues and feature requests are welcome on the [Issues page](https://github.com/Kairo-2081/LibraryManager/issues).

1. Fork the project.
2. Create a feature branch: `git checkout -b feature/short-name`
3. Commit your changes with a clear message.
4. Push the branch: `git push origin feature/short-name`
5. Open a pull request.

## License

Released under the [MIT License](./LICENSE). The bundled fonts keep their own SIL Open
Font License, included next to them in `fonts/`.
