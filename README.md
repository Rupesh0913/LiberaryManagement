# Library Management System

## Overview
This project is a console-based Library Management System implemented in Java.  
It allows librarians to manage books, patrons, and lending operations efficiently.  

The system demonstrates strong understanding of:
- Object-Oriented Programming (OOP)
- SOLID principles
- Design patterns
- Layered architecture

---

## Features

### Book Management
- Add books
- Remove books
- Update book details
- Search books by:
    - Title
    - Author
    - ISBN

### Patron Management
- Add patrons
- Update patron information
- View all patrons
- Track borrowing history

### Lending System
- Borrow books
- Return books
- Prevent borrowing unavailable books
- Prevent returning books not borrowed

### Inventory Tracking
- Tracks available and borrowed books using status

---

## Architecture

The project follows a layered architecture:

UI Layer (Console Menu)
↓
Service Layer (Business Logic)
↓
Repository Layer (Data Storage)
↓
Entity Layer (Domain Models)


---

## Design Patterns Used

### 1. Singleton Pattern
Used in:
IdGenerator

Ensures only one instance exists for generating unique IDs.

---

### 2. Factory Pattern
Used in:
BookFactory

Encapsulates book object creation and ID assignment logic.

---

## SOLID Principles Applied

- **Single Responsibility** → Each class has one job
- **Open/Closed** → System is extensible without modification
- **Liskov Substitution** → Repositories follow interface contracts
- **Interface Segregation** → Small focused interfaces
- **Dependency Inversion** → Services depend on repository interfaces

---

## Logging
The system uses Java's built-in logging framework:

java.util.logging.Logger

---

## Technologies Used
- Java
- Collections Framework (List, Map)
- Java Logging API

---

## How to Run

Compile:

javac Main.java


Run:

java Main


---

## Project Structure
```
com.library
├── entity
├── repository
├── service
├── factory
├── util
└── main
```
---

Developed as part of an OOP & Design Principles assignment.
📊 UML Class Diagram
```
+------------------+
|      Book        |
+------------------+
| id               |
| title            |
| author           |
| isbn             |
| publicationYear  |
| status           |
+------------------+
| borrowBook()     |
| returnBook()     |
| reserveBook()    |
+------------------+

+------------------+
|     Patron       |
+------------------+
| id               |
| name             |
| email            |
| history          |
+------------------+
| addLoanRecord()  |
| getActiveLoan()  |
+------------------+

+------------------+
|   LoanRecord     |
+------------------+
| book             |
| loanDate         |
| returnDate       |
+------------------+
| markReturned()   |
| isReturned()     |
+------------------+

+----------------------+
|  BookRepository      |
+----------------------+
| save()               |
| findById()           |
| findAll()            |
| delete()             |
+----------------------+

+----------------------+
| InMemoryBookRepo     |
+----------------------+
| Map storage          |
+----------------------+

+----------------------+
| BookService          |
+----------------------+
| addBook()            |
| updateBook()         |
| removeBook()         |
| searchBooks()        |
+----------------------+

+----------------------+
| PatronService        |
+----------------------+
| addPatron()          |
| updatePatron()       |
| getAllPatrons()      |
+----------------------+

+----------------------+
| LendingService       |
+----------------------+
| checkoutBook()       |
| returnBook()         |
+----------------------+

+----------------------+
| BookFactory          |
+----------------------+
| createBook()         |
+----------------------+


+----------------------+
| IdGenerator          |
+----------------------+
| nextBookId()         |
| nextPatronId()       |
+----------------------+
```


