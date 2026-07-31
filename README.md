# Smart Expense Tracker API

## Overview

Smart Expense Tracker API is a RESTful web application built using Java Spring Boot. It helps users manage personal expenses by providing APIs to add, view, filter, calculate, and delete expenses. The application stores data in memory using an ArrayList and does not require a database.

## Features

- Add a new expense
- View all expenses
- Filter expenses by category
- Calculate total expenses
- Calculate total expenses by category
- Delete an expense by ID

## Technologies Used

- Java 21
- Spring Boot
- Maven
- JUnit 5
- REST API

## Project Structure

```
expense-tracker/
│── src/
│   ├── main/
│   │   └── java/
│   │       └── com.example.expense_tracker/
│   │           ├── controller/
│   │           ├── model/
│   │           ├── repository/
│   │           ├── service/
│   │           └── ExpenseTrackerApplication.java
│   └── test/
│       └── java/
│           ├── ExpenseTrackerApplicationTests.java
│           └── repository/
│               └── ExpenseRepositoryTest.java
│
├── README.md
├── AI_NOTES.md
└── pom.xml
```

## Installation

Clone the repository:

```bash
git clone <repository-url>
```

Navigate to the project directory:

```bash
cd expense-tracker
```

Install dependencies:

```bash
mvn clean install
```

## Running the Application

```bash
mvn spring-boot:run
```

The application will start on:

```
http://localhost:8080
```

## API Endpoints

### Add Expense

**POST** `/expenses`

Example Request:

```json
{
  "title": "Pizza",
  "amount": 250,
  "category": "Food",
  "date": "2026-07-31"
}
```

### Get All Expenses

**GET** `/expenses`

### Get Expenses by Category

**GET** `/expenses/category?category=Personal`

### Get Total Expenses

**GET** `/expenses/total`

### Get Total Expenses by Category

**GET** `/expenses/total/category?category=Personal`

### Delete Expense

**DELETE** `/expenses/{id}`

Example:

```
DELETE /expenses/1
```

## Running Tests

```bash
mvn test
```

## Author

Varun