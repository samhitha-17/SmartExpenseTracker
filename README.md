# Smart Expense Tracker

A Java Swing-based desktop application for managing daily expenses, tracking spending patterns, and organizing financial records.

## Overview

Smart Expense Tracker helps users record and manage their expenses through a simple graphical interface. It uses SQLite for local data storage and provides graphical reports to make spending patterns easier to understand.

## Features

- **Expense Management** – Add and manage daily expenses.
- **Category Tracking** – Organize expenses by category.
- **Graphical Reports** – Visualize spending through charts and pie charts.
- **Data Storage** – Store expense records using SQLite.
- **CSV Export** – Export expense records for further use.
- **Settings Management** – Store application settings in the database.

## Technologies Used

| Technology | Purpose |
|---|---|
| Java | Application development |
| Java Swing | Graphical user interface |
| SQLite | Local database |
| JDBC | Database connectivity |

## Project Structure

```text
SmartExpenseTracker/
│
├── DBConnection.java
├── ExpenseTracker.java
├── MANIFEST.MF
├── Run.bat
├── sqlite-jdbc-3.54.1.0.jar
└── README.md
```

## Requirements

- Java Development Kit (JDK)
- Windows operating system (for the provided launcher)
- SQLite JDBC driver (included in the repository)

## How to Run

1. Clone or download this repository.
2. Make sure Java JDK is installed and available in your system PATH.
3. Open the project folder.
4. Double-click `Run.bat`.
5. The launcher compiles the Java source files and starts the application.

Alternatively, run the following commands in the project directory:

```bash
javac -cp ".;sqlite-jdbc-3.54.1.0.jar" DBConnection.java ExpenseTracker.java

java -cp ".;sqlite-jdbc-3.54.1.0.jar" ExpenseTracker
```

## Database

The application uses SQLite to store expense records and settings.

The database file (`expenses.db`) is generated locally when the application runs. It is excluded from version control.

## Future Improvements

- Monthly and yearly expense summaries.
- Budget planning and tracking.
- Improved data visualization.
- Additional expense analysis features.

## Author

**Veda Samhitha**

[GitHub](https://github.com/samhitha-17) · [LinkedIn](https://www.linkedin.com/in/veda-sam)

---

*Developed as a Java desktop application project.*