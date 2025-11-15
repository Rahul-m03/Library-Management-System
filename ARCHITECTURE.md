# Library Management System - Architecture Diagram

## System Architecture Overview

```
┌─────────────────────────────────────────────────────────────────┐
│                    LIBRARY MANAGEMENT SYSTEM                     │
│                                                                  │
│  ┌────────────────────────┐      ┌─────────────────────────┐  │
│  │   DESKTOP APPLICATION  │      │   WEB APPLICATION       │  │
│  │      (Swing GUI)       │      │  (Servlets + JSP)       │  │
│  └────────────────────────┘      └─────────────────────────┘  │
│              │                              │                    │
│              ├──────────────┬───────────────┤                   │
│              │              │               │                    │
│              ▼              ▼               ▼                    │
│  ┌──────────────────────────────────────────────────────────┐  │
│  │                    BUSINESS LOGIC LAYER                   │  │
│  │  ┌─────────┐  ┌─────────┐  ┌──────────────┐            │  │
│  │  │ BookDAO │  │ UserDAO │  │TransactionDAO│            │  │
│  │  └─────────┘  └─────────┘  └──────────────┘            │  │
│  └──────────────────────────────────────────────────────────┘  │
│                              │                                   │
│                              ▼                                   │
│  ┌──────────────────────────────────────────────────────────┐  │
│  │              DATABASE CONNECTION UTILITY (JDBC)           │  │
│  │                 DatabaseConnection.java                   │  │
│  └──────────────────────────────────────────────────────────┘  │
│                              │                                   │
│                              ▼                                   │
│  ┌──────────────────────────────────────────────────────────┐  │
│  │                    MySQL DATABASE                         │  │
│  │  ┌────────┐  ┌────────┐  ┌──────────────┐              │  │
│  │  │ books  │  │ users  │  │ transactions │              │  │
│  │  └────────┘  └────────┘  └──────────────┘              │  │
│  └──────────────────────────────────────────────────────────┘  │
└─────────────────────────────────────────────────────────────────┘
```

## Component Interaction Flow

### Desktop Application Flow (Swing)
```
User Input → GUI Event → Controller Logic → DAO → JDBC → Database
                ↓
           Update GUI
```

### Web Application Flow (Servlets + JSP)
```
Browser → HTTP Request → Servlet (Controller) → DAO → JDBC → Database
                              ↓                                    ↓
                         JSP (View) ← Forward ← Servlet ← ResultSet
                              ↓
                        HTTP Response → Browser
```

## MVC Architecture

```
┌─────────────────────────────────────────────────────────┐
│                        MODEL                            │
│  ┌────────────┐  ┌────────────┐  ┌──────────────┐     │
│  │  Book.java │  │  User.java │  │Transaction.  │     │
│  │            │  │            │  │    java      │     │
│  └────────────┘  └────────────┘  └──────────────┘     │
└─────────────────────────────────────────────────────────┘
                        ▲
                        │
┌───────────────────────┴─────────────────────────────────┐
│                     CONTROLLER                           │
│  Desktop: LibraryManagementGUI.java                     │
│  Web:     BookServlet, UserServlet, TransactionServlet  │
└───────────────────────┬─────────────────────────────────┘
                        │
                        ▼
┌─────────────────────────────────────────────────────────┐
│                       VIEW                              │
│  Desktop: Swing Components (JPanel, JTable, etc.)      │
│  Web:     JSP Pages (login.jsp, books.jsp, etc.)       │
└─────────────────────────────────────────────────────────┘
```

## DAO Pattern Implementation

```
┌────────────────────────────────────────────────────┐
│              Application Layer                     │
│   (Servlets, GUI Event Handlers)                  │
└──────────────┬─────────────────────────────────────┘
               │
               ▼
┌────────────────────────────────────────────────────┐
│                 DAO Interface                      │
│   (BookDAO, UserDAO, TransactionDAO)              │
│   ┌──────────┐  ┌──────────┐  ┌──────────┐       │
│   │ add()    │  │ update() │  │ delete() │       │
│   │ getById()│  │ getAll() │  │ search() │       │
│   └──────────┘  └──────────┘  └──────────┘       │
└──────────────┬─────────────────────────────────────┘
               │
               ▼
┌────────────────────────────────────────────────────┐
│          Database Connection Utility               │
│         (DatabaseConnection.java)                  │
└──────────────┬─────────────────────────────────────┘
               │
               ▼
┌────────────────────────────────────────────────────┐
│              MySQL Database                        │
└────────────────────────────────────────────────────┘
```

## Technology Stack Layers

```
┌─────────────────────────────────────────────────────────┐
│                  PRESENTATION LAYER                     │
│  ┌──────────────────┐       ┌──────────────────┐       │
│  │   Swing GUI      │       │   JSP Pages      │       │
│  │  (Desktop UI)    │       │   (Web UI)       │       │
│  └──────────────────┘       └──────────────────┘       │
└─────────────────────────────────────────────────────────┘
                        ▼
┌─────────────────────────────────────────────────────────┐
│                  APPLICATION LAYER                      │
│  ┌──────────────────┐       ┌──────────────────┐       │
│  │  GUI Controllers │       │    Servlets      │       │
│  │  Event Handlers  │       │  (Controllers)   │       │
│  └──────────────────┘       └──────────────────┘       │
└─────────────────────────────────────────────────────────┘
                        ▼
┌─────────────────────────────────────────────────────────┐
│                   BUSINESS LAYER                        │
│           Model Classes + DAO Classes                   │
│  (Book, User, Transaction + BookDAO, UserDAO, etc.)    │
└─────────────────────────────────────────────────────────┘
                        ▼
┌─────────────────────────────────────────────────────────┐
│                 DATA ACCESS LAYER                       │
│              JDBC (DatabaseConnection)                  │
└─────────────────────────────────────────────────────────┘
                        ▼
┌─────────────────────────────────────────────────────────┐
│                   DATABASE LAYER                        │
│          MySQL (books, users, transactions)            │
└─────────────────────────────────────────────────────────┘
```

## Request-Response Flow

### Desktop Application (Swing)
```
User clicks "Add Book" button
         ↓
ActionListener triggered
         ↓
showAddBookDialog() method called
         ↓
JDialog displayed with form
         ↓
User fills form and clicks Save
         ↓
Create Book object
         ↓
bookDAO.addBook(book)
         ↓
JDBC PreparedStatement
         ↓
INSERT query to MySQL
         ↓
Database updated
         ↓
Success/Failure returned
         ↓
Update JTable with new data
         ↓
Show confirmation message
```

### Web Application (Servlets + JSP)
```
User submits "Add Book" form
         ↓
HTTP POST to BookServlet
         ↓
doPost() method called
         ↓
Extract form parameters
         ↓
Create Book object
         ↓
bookDAO.addBook(book)
         ↓
JDBC PreparedStatement
         ↓
INSERT query to MySQL
         ↓
Database updated
         ↓
Set success message
         ↓
Redirect to BookServlet
         ↓
doGet() method called
         ↓
bookDAO.getAllBooks()
         ↓
Forward to books.jsp
         ↓
JSP renders book list
         ↓
HTML response to browser
```

## Database Relationships

```
┌─────────────────┐
│     USERS       │
│   (user_id)     │───────┐
│   username      │       │
│   password      │       │ 1
│   full_name     │       │
│   email         │       │
│   user_type     │       │
└─────────────────┘       │
                          │
                          │ N
                     ┌────▼─────────┐
                     │ TRANSACTIONS │
                     │(transaction_id)
                     │   book_id    │
                     │   user_id    │
                     │   issue_date │
                     │   due_date   │
                     │   return_date│
                     │   status     │
                     │   fine_amount│
                     └────▲─────────┘
                          │ N
                          │
                          │ 1
┌─────────────────┐       │
│     BOOKS       │───────┘
│   (book_id)     │
│   title         │
│   author        │
│   isbn          │
│   publisher     │
│   category      │
│   quantity      │
│   available_qty │
└─────────────────┘
```

## Session Management Flow

```
User Login
    ↓
Credentials submitted to UserServlet
    ↓
userDAO.authenticateUser()
    ↓
User object retrieved from database
    ↓
session.setAttribute("user", user)
    ↓
User logged in - session created
    ↓
All pages check: session.getAttribute("user")
    ↓
If null → redirect to login.jsp
If not null → allow access
    ↓
User Logout → session.invalidate()
```

## Key Design Principles

1. **Separation of Concerns**
   - Model, View, Controller separated
   - DAO layer abstracts database operations

2. **DRY (Don't Repeat Yourself)**
   - Reusable header.jsp and footer.jsp
   - Utility class for database connections

3. **Single Responsibility**
   - Each class has one clear purpose
   - Servlets handle HTTP, DAOs handle data

4. **Dependency Management**
   - DAOs depend on DatabaseConnection
   - Servlets depend on DAOs
   - Views depend on nothing (loose coupling)

---

This architecture ensures:
✅ Maintainability
✅ Scalability
✅ Testability
✅ Reusability
✅ Clear separation of concerns
