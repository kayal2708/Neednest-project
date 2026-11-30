# Neednest-project

# NeedNest – A Console-Based Request Management System

## Project Overview

NeedNest is a console-based request management system developed using Java, MySQL, and JDBC.

The application helps users maintain records of essential-item requests in a centralized database. Users can add new requests, view existing requests, update request status, and delete records through a simple menu-driven interface.

The project demonstrates Java programming, database connectivity, and CRUD operations using MySQL.

## Problem Statement

Maintaining request details manually can make it difficult to add new records, find existing requests, track their completion status, and remove records that are no longer required.

NeedNest provides a simple database-backed application to manage item requests efficiently through a command-line interface.

## Objectives

- Develop a menu-driven Java application for managing item requests.
- Store request information in a MySQL relational database.
- Add and display request records.
- Update request status as Pending or Completed.
- Delete requests using their unique ID.
- Demonstrate Java–MySQL connectivity using JDBC.

## Features

### Add Request
Allows users to enter a person's name and the item required. The application validates the input and stores the request in the database.

### View Requests
Displays all saved requests with their ID, name, required item, and status.

### Update Request Status
Allows users to update the status of a request using its ID. The accepted statuses are Pending and Completed.

### Delete Request
Allows users to delete a request using its unique ID.

### Menu-Driven Interface
Provides a simple console menu to perform request management operations.

## Technologies Used

- Java
- MySQL
- JDBC
- MySQL Connector/J
- SQL
- Windows Command Prompt

## Java Concepts Used

- Methods
- Control statements
- Switch statement
- Do-while loop
- Exception handling
- Scanner for user input
- JDBC connectivity
- PreparedStatement
- Try-with-resources

## Database Design

The project uses a MySQL database named `neednest` and a table named `requests`.

### Request Table

| Field | Description |
|---|---|
| id | Unique request ID |
| name | Name of the person |
| item | Required item |
| status | Request status |

The request status is maintained as Pending or Completed.

## Database Operations

The application supports the following CRUD operations:

- Create – Add a new request
- Read – View existing requests
- Update – Modify request status
- Delete – Remove a request

Parameterized SQL statements are used for database operations.

## System Architecture

The project follows a simple two-tier architecture.

User → Java Console Application → JDBC → MySQL Database

Java handles user input and application logic, while MySQL stores the request records. JDBC provides communication between the Java application and the database.

## Project Structure

```text
NeedNest/
│
├── NeedNest.java
├── lib/
│   └── mysql-connector-j.jar
├── database/
│   └── neednest.sql
├── screenshots/
│   └── project screenshots
├── docs/
│   └── NeedNest_Project_Report.pdf
└── README.md
```

## Software Requirements

- Java Development Kit (JDK)
- MySQL Server
- MySQL Connector/J
- Command Prompt
- MySQL Workbench (for database setup)

## Database Setup

1. Open MySQL Workbench.
2. Create a database named `neednest`.
3. Create the `requests` table with the required fields.
4. Configure the database connection in the Java source code.
5. Ensure that MySQL Server is running.

## How to Run the Project

1. Clone or download this repository.
2. Open the project folder in your Java development environment.
3. Configure the MySQL database connection.
4. Add the MySQL Connector/J JAR to the classpath.
5. Compile and run the Java program.

Example commands on Windows:

```bash
javac -cp ".;lib/mysql-connector-j.jar" NeedNest.java

java -cp ".;lib/mysql-connector-j.jar" NeedNest
```

Replace `mysql-connector-j.jar` with the actual JAR filename in your `lib` folder.

## Testing

The application was tested for the following operations:

- Adding a request
- Viewing saved requests
- Updating request status
- Deleting a request
- Handling empty request fields
- Handling invalid menu choices
- Validating request status
- Exiting the application

## Limitations

- Console-based interface
- No graphical or web interface
- No user authentication
- No donor or organisation account management
- No automatic donation matching
- No notification system
- Request status limited to Pending and Completed

## Future Enhancements

- Donor and organisation registration
- Donation matching functionality
- Priority-based request management
- Donation tracking
- Search and filter options
- Graphical or web-based interface
- User authentication and role management

## Project Team

**Kayalvizhi V**  
B.Tech Information Technology

**Harshini K**  
B.Tech Information Technology

Rajalakshmi Engineering College, Thandalam

## Academic Project

Developed as part of the academic coursework for:

- CS23332 – Database Management Systems
- CS23333 – Object-Oriented Programming using Java

## Conclusion

NeedNest demonstrates a simple and practical approach to managing item requests using Java and MySQL.

The project provides hands-on experience in Java programming, JDBC connectivity, SQL operations, exception handling, and database management.
