# Password Vault (Java Console App)

A **console-based password manager** built in Java using **OOP, JDBC, and AES encryption**.

## Features

- User Registration & Login
- Add, View, Update, Delete Vault Entries
- AES Encryption for stored passwords
- User-specific password isolation
- Fully menu-driven console interface

## Tech Stack

- Java (OOP, JDBC)
- MySQL
- AES Encryption (Javax.crypto)

## Configuration

Update database credentials in `DBConnection.java` before running:

```java
final String username = "YOUR_DB_USERNAME";
final String password = "YOUR_DB_PASSWORD";
