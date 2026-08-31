# Library System

A REST API for managing a library's book borrowing workflow. Built with Spring Boot.

## About

This project provides a backend API where students can browse books and request to borrow them, and admins can manage the book catalog and approve or reject borrow requests. Authentication is handled using JWT tokens.

## Tech Stack

- Java 17
- Spring Boot 3.4.5
- Spring Security with JWT (jjwt 0.12.3)
- Spring Data JPA
- H2 in-memory database
- Maven

## Features

- User registration and login with JWT authentication
- Role-based access control (ADMIN and STUDENT roles)
- Full CRUD operations for books (admin only)
- Book borrowing workflow: request, approve, reject, return
- Borrow history tracking with request date, approval date, due date, and return date
- Input validation

## API Endpoints

### Authentication (Public)

- `POST /api/auth/signup` - Register a new user
- `POST /api/auth/login` - Login and receive JWT token

### Books

- `GET /api/books` - Get all books (authenticated)
- `GET /api/books/{id}` - Get a book by ID (authenticated)
- `POST /api/books` - Add a new book (admin)
- `PUT /api/books/{id}` - Update a book (admin)
- `DELETE /api/books/{id}` - Delete a book (admin)

### Borrowing

- `POST /api/borrows/request?bookId={id}` - Request to borrow a book (student)
- `PUT /api/borrows/{id}/approve` - Approve a borrow request (admin)
- `PUT /api/borrows/{id}/reject` - Reject a borrow request (admin)
- `PUT /api/borrows/{id}/return` - Return a borrowed book (student)
- `GET /api/borrows/my-requests` - View own borrow history (student)
- `GET /api/borrows/pending` - View all pending requests (admin)

## Getting Started

### Prerequisites

- Java 17 or higher
- Maven

### Setup

1. Clone the repository:
git clone https://github.com/adelekeemmanuel01/library.git cd library


2. Set the JWT secret as an environment variable:

export JWT_SECRET=your-secret-key


3. Run the application:

./mvnw spring-boot:run


The server starts on port 8081. The H2 console is available at `http://localhost:8081/h2-console`.


