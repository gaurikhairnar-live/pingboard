# PingBoard

PingBoard is a website and API monitoring system built using Java. It allows users to register, create monitors for their websites or APIs, and track whether they are UP or DOWN. It records monitoring results, response times, and incidents whenever a monitored service goes down or recovers.

## Tech Stack

- Java 17
- Maven
- MySQL 8
- JDBC
- HikariCP

## Database Setup

### 1. Create Database and User

Log in to MySQL as root and execute:

```sql
CREATE DATABASE pingboard CHARACTER SET utf8mb4;
CREATE USER 'pingboard'@'localhost' IDENTIFIED BY 'your_password';
GRANT ALL PRIVILEGES ON pingboard.* TO 'pingboard'@'localhost';
```

### 2. Create Tables

Run the schema file:

```bash
mysql -u pingboard -p pingboard < db/schema.sql
```

## ER Diagram

![PingBoard ER Diagram](docs/er-diagram.png)