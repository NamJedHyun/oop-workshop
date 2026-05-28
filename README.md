# Secure Records App

A simple JavaFX desktop application with MySQL database integration that allows users to securely log in and manage records using CRUD operations.

## Features

- User Login System
- Dashboard Navigation
- Records Management
- Add and Delete Records
- MySQL Database Connection
- Secure Environment Variables using `.env`
- MVC Architecture
- JavaFX GUI with Multiple Scenes
- Maven Project Structure

## Technologies Used

- Java 17
- JavaFX
- MySQL
- JDBC
- Maven
- HikariCP
- BCrypt
- dotenv-java

## Project Structure

```plaintext
SecureRecordsApp
├── src
│   ├── main
│   │   ├── java
│   │   └── resources
├── pom.xml
├── .env.example
├── .gitignore
```

## Environment Setup

Create a `.env` file in the project root:

```env
DB_HOST=localhost
DB_PORT=3306
DB_NAME=secure_records
DB_USER=root
DB_PASSWORD=your_password
```

## Database Setup

1. Open MySQL Workbench
2. Create database:

```sql
CREATE DATABASE secure_records;
```

3. Use the database:

```sql
USE secure_records;
```

4. Create users table:

```sql
CREATE TABLE users (
    id INT PRIMARY KEY AUTO_INCREMENT,
    username VARCHAR(50),
    password VARCHAR(255)
);
```

5. Create records table:

```sql
CREATE TABLE records (
    id INT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(100),
    email VARCHAR(100)
);
```

6. Insert sample admin account:

```sql
INSERT INTO users(username, password)
VALUES('admin', 'admin123');
```

## Running the Application

1. Open project in IntelliJ IDEA
2. Reload Maven dependencies
3. Run `Main.java`
4. Login using:

```plaintext
Username: admin
Password: admin123
```

## Screens

- Login Screen
- Dashboard Screen
- Records Management Screen

## Security Notes

- Database credentials are stored in `.env`
- `.env` is excluded from Git using `.gitignore`
- Sensitive credentials are not hardcoded

## Author

Developed for academic purposes using JavaFX and MySQL.
