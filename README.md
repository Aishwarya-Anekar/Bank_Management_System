# 🏦 Bank Management System

A desktop-based **Bank Management System** developed using **Java Swing** and **MySQL**. The application simulates common banking and ATM operations through a graphical user interface and JDBC-based database connectivity.

The project demonstrates core concepts of **Java GUI development, event-driven programming, JDBC, MySQL database integration, object-oriented programming, and transaction management**.

---

## 📌 Project Overview

The Bank Management System provides a simple banking interface where users can create an account and perform essential banking operations.

The application follows a multi-step account registration process and provides an ATM-style transaction interface after successful account creation.

### Main Functionalities

* 👤 Customer registration
* 🏦 Account type selection
* 💳 ATM card number generation
* 🔐 PIN generation
* 💰 Initial account balance
* 💵 Cash deposit
* 💸 Cash withdrawal
* ⚡ Fast cash withdrawal
* 📊 Balance enquiry
* 🧾 Mini statement
* 🔑 PIN change
* 🚪 Secure application exit
* 🗄️ MySQL database connectivity

---

## ✨ Features

### 1. Customer Registration

Users can enter their personal and account-related information through a multi-page registration process.

The application collects:

* Personal information
* Contact information
* Account information
* Account type
* Banking services

---

### 2. Account Type Selection

Users can select from different account types:

* Saving Account
* Fixed Deposit Account
* Current Account
* Recurring Deposit Account

---

### 3. ATM Card & PIN Generation

After completing account registration, the system generates:

* 16-digit ATM card number
* 4-digit PIN

The generated credentials are stored in the database and used for subsequent authentication.

---

### 4. ATM Transaction Interface

After successful account creation, users can access an ATM-style transaction screen.

Available operations include:

* **Deposit**
* **Cash Withdrawal**
* **Fast Cash**
* **Balance Enquiry**
* **Mini Statement**
* **PIN Change**
* **Exit**

The transaction interface is implemented using Java Swing components and event listeners.

---

### 5. Deposit

Users can add money to their bank account.

The deposited amount is reflected in the account balance and transaction records.

---

### 6. Cash Withdrawal

Users can withdraw money from their account after authentication.

The system checks the available balance before processing the withdrawal.

---

### 7. Fast Cash

The Fast Cash feature provides predefined withdrawal amounts for quicker ATM transactions.

---

### 8. Balance Enquiry

Users can check their current account balance without performing a transaction.

---

### 9. Mini Statement

Users can view recent account transactions through the mini-statement functionality.

---

### 10. PIN Change

Users can update their existing ATM PIN through the PIN Change option.

---

## 🛠️ Technologies Used

| Technology                      | Purpose                                        |
| ------------------------------- | ---------------------------------------------- |
| **Java**                        | Core application development                   |
| **Java Swing / AWT**            | Graphical User Interface                       |
| **JDBC**                        | Database connectivity                          |
| **MySQL**                       | Storing customer, account and transaction data |
| **NetBeans**                    | Development environment                        |
| **Apache Ant**                  | Project build system                           |
| **Object-Oriented Programming** | Application architecture                       |

The repository contains a NetBeans project structure with `build.xml`, `manifest.mf`, `nbproject`, and Java source files.

---

## 🏗️ Project Architecture

The application is organized around different Java classes responsible for individual banking operations.

```text
Bank_Management_System/
│
└── AJP_Project/
    │
    └── AJP_Project/
        │
        ├── src/
        │   └── ajp_project/
        │       │
        │       ├── Account_Details.java
        │       ├── Additional_details.java
        │       ├── Deposit.java
        │       ├── Transaction.java
        │       ├── withdrawal.java
        │       ├── fast_cash.java
        │       ├── balance_enquiry.java
        │       ├── pinchange.java
        │       ├── mini_statements.java
        │       ├── maininterface.java
        │       ├── conn.java
        │       └── ...
        │
        ├── nbproject/
        ├── build.xml
        ├── manifest.mf
        └── applet.policy
```

> The exact file structure may change as the project is cleaned and reorganized.

---

## 🔄 Application Flow

```text
                ┌──────────────────────┐
                │      Application     │
                └──────────┬───────────┘
                           │
                           ▼
                ┌──────────────────────┐
                │ Customer Registration│
                └──────────┬───────────┘
                           │
                           ▼
                ┌──────────────────────┐
                │ Account Information  │
                └──────────┬───────────┘
                           │
                           ▼
                ┌──────────────────────┐
                │ Card & PIN Generation│
                └──────────┬───────────┘
                           │
                           ▼
                ┌──────────────────────┐
                │   ATM / Login Page   │
                └──────────┬───────────┘
                           │
             ┌─────────────┼─────────────┐
             │             │             │
             ▼             ▼             ▼
          Deposit      Withdrawal    Fast Cash
             │             │             │
             └─────────────┼─────────────┘
                           │
             ┌─────────────┼─────────────┐
             ▼             ▼             ▼
       Balance Enquiry  Mini Statement  PIN Change
                           │
                           ▼
                     MySQL Database
```

---

## 🗄️ Database

The application uses **MySQL** as its backend database and communicates with the database through **JDBC**.

The database stores information related to:

* Customer registration
* Account details
* Login credentials
* Card information
* Account balance
* Transactions

The application uses SQL `INSERT`, `DELETE`, and other database operations from the Java application.

---

## 🔌 Database Connectivity

The Java application uses JDBC to communicate with MySQL.

A typical setup requires:

```text
Java Application
       │
       ▼
      JDBC
       │
       ▼
     MySQL
```

Before running the application, configure the database connection according to your local MySQL installation.

---

## 🚀 Getting Started

### Prerequisites

Install the following:

* Java JDK
* MySQL Server
* MySQL Workbench
* NetBeans IDE
* MySQL JDBC Driver

---

## ⚙️ Installation

### 1. Clone the repository

```bash
git clone https://github.com/Aishwarya-Anekar/Bank_Management_System.git
```

### 2. Open the project

Open the project in **NetBeans IDE**.

Navigate to:

```text
AJP_Project/AJP_Project
```

---

### 3. Configure MySQL

Create a MySQL database for the application.

Example:

```sql
CREATE DATABASE bank_management_system;
```

Create the required tables based on the SQL queries used by the application.

---

### 4. Configure JDBC Connection

Update the database connection configuration in the project's database connectivity class.

Typical configuration:

```java
Connection con = DriverManager.getConnection(
    "jdbc:mysql://localhost:3306/bank_management_system",
    "root",
    "your_password"
);
```

> Replace the username, password and database name with your local configuration.

---

### 5. Add MySQL JDBC Driver

Make sure the MySQL Connector/J library is available in the project's classpath.

---

### 6. Build and Run

Using NetBeans:

```text
Clean and Build Project
        ↓
Run Project
```

The application will launch its graphical banking interface.

---

## 💻 Core Java Concepts Demonstrated

This project demonstrates several important Java concepts:

### Object-Oriented Programming

* Classes and objects
* Encapsulation
* Constructors
* Method implementation
* Inheritance through Swing components
* Interfaces

### Event Handling

The application uses:

```java
ActionListener
ItemListener
ActionEvent
ItemEvent
```

for handling user interactions.

For example, the transaction screen implements `ActionListener` to respond to buttons such as Deposit, Withdrawal, Fast Cash, Balance Enquiry and PIN Change.

### GUI Development

The application uses:

```text
JFrame
JLabel
JButton
JTextField
JRadioButton
JCheckBox
JOptionPane
```

to create the graphical user interface.

### Database Programming

The application uses:

```text
JDBC
Connection
Statement
SQL Queries
MySQL
```

for persistent data storage.

---

## 📂 Major Modules

| Module              | Responsibility                      |
| ------------------- | ----------------------------------- |
| Registration        | Collects customer information       |
| Account Details     | Creates banking account information |
| Login               | Authenticates users                 |
| Transaction         | Displays available ATM operations   |
| Deposit             | Handles deposits                    |
| Withdrawal          | Handles cash withdrawals            |
| Fast Cash           | Handles predefined withdrawals      |
| Balance Enquiry     | Displays account balance            |
| Mini Statement      | Displays transaction history        |
| PIN Change          | Updates ATM PIN                     |
| Database Connection | Connects Java application to MySQL  |

---

## 🔐 Security Considerations

This project is primarily an educational banking-system simulation.

For a production banking application, additional security mechanisms would be required, including:

* Password/PIN hashing
* Prepared statements
* Input validation
* Secure credential storage
* Session management
* Role-based authorization
* Transaction atomicity
* Audit logging
* Encryption
* Secure secrets management

---

## ⚠️ Current Project Limitations

The current implementation is a desktop academic project and has some areas that can be improved:

* Database credentials should not be hard-coded.
* SQL queries should use `PreparedStatement` instead of string concatenation.
* Sensitive credentials should be securely stored.
* Windows-specific image paths should be replaced with relative/resource paths.
* Generated `.class` files should not be committed to Git.
* JVM crash logs such as `hs_err_pid*.log` should be removed from the repository.
* Database schema/setup scripts should be included.
* Automated unit/integration tests can be added.
* Maven or Gradle can be introduced for dependency management.

---

## 🔮 Future Enhancements

Possible improvements include:

* [ ] Convert the application to JavaFX
* [ ] Add secure authentication
* [ ] Use `PreparedStatement` throughout the application
* [ ] Add password/PIN hashing
* [ ] Add proper transaction management
* [ ] Add database migration scripts
* [ ] Add automated testing
* [ ] Add transaction filtering
* [ ] Add downloadable account statements
* [ ] Add admin dashboard
* [ ] Add customer profile management
* [ ] Improve UI/UX
* [ ] Add application logging
* [ ] Package the application as an executable JAR

---

## 🎯 Learning Outcomes

This project helped demonstrate practical experience with:

* Java programming
* Swing GUI development
* Event-driven programming
* JDBC
* MySQL
* SQL queries
* Object-oriented programming
* Desktop application development
* Basic banking workflows
* Database-driven applications

---

## 📸 Screenshots

Add screenshots of the following screens to showcase the project:

```text
1. Login Screen
2. Customer Registration
3. Account Details
4. ATM Transaction Screen
5. Deposit
6. Cash Withdrawal
7. Fast Cash
8. Balance Enquiry
9. Mini Statement
10. PIN Change
```

Example:

```markdown
![ATM Transaction Screen](path/to/screenshot.png)
```
---

## 📄 License

This project is intended for **educational and learning purposes**.

You are welcome to study and modify the project for educational use.
