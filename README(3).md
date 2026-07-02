# Library Management System (JDBC)

## Project Overview

This is a console-based Library Management System developed using
**Java, JDBC, and MySQL**. The project allows users to register, log in,
browse books, purchase books, and view their purchase history. It
demonstrates the use of JDBC for database connectivity and transaction
management.

------------------------------------------------------------------------

## Features

-   User Registration
-   Login using Email and Password
-   Login using Phone Number and OTP
-   Continue as Guest
-   View Available Books
-   Search Books
-   Purchase Books
-   View Purchase History
-   JDBC Transaction Management (Commit & Rollback)

------------------------------------------------------------------------

## Technologies Used

-   Java
-   JDBC
-   MySQL
-   Eclipse IDE

------------------------------------------------------------------------

## Database Tables

-   `users`
-   `books`
-   `purchase_history`

------------------------------------------------------------------------

## Project Structure

``` text
src
│
├── books
├── connection
├── guest
├── main
├── otp
├── purchase
└── user
```

------------------------------------------------------------------------

## How to Run

1.  Clone the repository.
2.  Import the project into Eclipse IDE.
3.  Add the MySQL JDBC Connector JAR.
4.  Update the database username and password in `DBConnection.java`.
5.  Run `CreateDatabase.java` to create the tables.
6.  Run `InsertBooks.java` to insert sample book records.
7.  Run `LibraryManagement.java` to start the application.

------------------------------------------------------------------------

## Key Concepts Used

-   JDBC Connectivity
-   PreparedStatement
-   ResultSet
-   Transactions (Commit & Rollback)
-   Exception Handling
-   Object-Oriented Programming (OOP)

------------------------------------------------------------------------

## Future Improvements

-   Admin Module
-   Return Book
-   Password Encryption
-   GUI using Java Swing / JavaFX
-   Spring Boot Integration

------------------------------------------------------------------------

## Author

**Saquib Bin Halim**
