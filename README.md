# Expense Tracker

This is a simple Expense Tracker REST API developed using Spring Boot and MySQL. I built this project to practice Spring Boot, REST APIs, and database operations. It allows users to manage their daily expenses and perform basic expense analysis.

## Features

- Add a new expense
- View all expenses
- View an expense by ID
- Update expense details
- Delete an expense
- Search expenses by category
- Search expenses by payment mode
- Search expenses by title
- Find expenses greater than a given amount
- Calculate total expenses
- Find the highest and lowest expense
- View expenses for a particular month
- Input validation for user data

## Technologies Used

- Java
- Spring Boot
- Spring Data JPA
- Hibernate
- MySQL
- Maven
- Postman

## Project Structure

```
src
 ├── controller
 ├── service
 ├── repository
 ├── entity
 └── resources
```

## API Endpoints

| Method | Endpoint |
|--------|----------|
| POST | `/api/expenses` |
| GET | `/api/expenses` |
| GET | `/api/expenses/{id}` |
| PUT | `/api/expenses/{id}` |
| DELETE | `/api/expenses/{id}` |
| GET | `/api/expenses/category/{category}` |
| GET | `/api/expenses/paymentmode/{paymentMode}` |
| GET | `/api/expenses/title/{title}` |
| GET | `/api/expenses/amount/{amount}` |
| GET | `/api/expenses/total` |
| GET | `/api/expenses/highestexpense` |
| GET | `/api/expenses/lowestexpense` |
| GET | `/api/expenses/month/{month}` |

## Getting Started

1. Clone this repository.
2. Open it in IntelliJ IDEA.
3. Create a MySQL database.
4. Update the database details in `application.properties`.
5. Run the Spring Boot application.
6. Test the APIs using Postman.

## Future Improvements

Some features I plan to add in the future:

- Global Exception Handling
- Spring Security
- JWT Authentication
- Swagger Documentation
- Pagination and Sorting
- Docker
- Microservices

## About This Project

This project was created as part of my Spring Boot learning journey. It helped me understand REST APIs, layered architecture, Spring Data JPA, validation, and implementing business logic beyond basic CRUD operations.
