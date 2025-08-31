# Task Manager API

A RESTful API for managing tasks built with Spring Boot, Kotlin, and MySQL.

## Features

- **CRUD Operations**: Create, Read, Update, and Delete tasks
- **Task Management**: Title, description, status, priority, and due dates
- **Data Validation**: Input validation with custom error messages
- **Exception Handling**: Global exception handling with proper HTTP status codes
- **Database Migration**: Flyway migrations for database schema management
- **Dockerized**: Complete Docker setup with MySQL database

## Tech Stack

- **Backend**: Spring Boot 3.5.5
- **Language**: Kotlin 1.9.25
- **Database**: MySQL 8.0
- **Migration**: Flyway
- **Build Tool**: Gradle
- **Container**: Docker & Docker Compose
- **Java Version**: 17

## API Endpoints

| Method | Endpoint          | Description          |
| ------ | ----------------- | -------------------- |
| GET    | `/api/tasks`      | Get all tasks        |
| GET    | `/api/tasks/{id}` | Get task by ID       |
| POST   | `/api/tasks`      | Create new task      |
| PUT    | `/api/tasks/{id}` | Update existing task |
| DELETE | `/api/tasks/{id}` | Delete task          |

## Task Model

```json
{
  "id": 1,
  "title": "Sample Task",
  "description": "Task description",
  "status": "PENDING",
  "priority": "HIGH",
  "dueDate": "2025-12-31T23:59:59",
  "createdAt": "2025-08-31T10:00:00",
  "updatedAt": "2025-08-31T10:00:00"
}
```

### Task Status

- `PENDING`
- `COMPLETED`

### Task Priority

- `LOW`
- `MEDIUM`
- `HIGH`
- `URGENT`

## Getting Started with Docker

### Prerequisites

- Docker
- Docker Compose

### Run the Application

1. **Clone the repository**

   ```bash
   git clone <repository-url>
   cd taskmanager
   ```

2. **Start the application**

   ```bash
   docker-compose up -d
   ```

3. **Access the API**
   - API: http://localhost:8080/api/tasks
   - MySQL: localhost:3306

### Docker Services

- **MySQL Database**: Port 3306
- **Spring Boot API**: Port 8080

## Local Development

### Prerequisites

- Java 17
- Docker (for MySQL)

### Setup

1. **Start MySQL with Docker**

   ```bash
   docker-compose up -d mysql
   ```

2. **Run the application**
   ```bash
   ./gradlew bootRun
   ```

## Database Schema

The application uses Flyway migrations located in `src/main/resources/db/migration/`:

- **V1\_\_Create_tasks_table.sql**: Creates the main tasks table with indexes

### Database Configuration

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/taskmanager
spring.datasource.username=taskuser
spring.datasource.password=taskpass
```

## Testing the API

### Create a Task

```bash
curl -X POST http://localhost:8080/api/tasks \
  -H "Content-Type: application/json" \
  -d '{
    "title": "Learn Spring Boot",
    "description": "Complete the Spring Boot tutorial",
    "priority": "HIGH",
    "dueDate": "2025-12-31T23:59:59"
  }'
```

### Get All Tasks

```bash
curl http://localhost:8080/api/tasks
```

### Get Task by ID

```bash
curl http://localhost:8080/api/tasks/1
```

### Update a Task

```bash
curl -X PUT http://localhost:8080/api/tasks/1 \
  -H "Content-Type: application/json" \
  -d '{
    "title": "Updated Task Title",
    "status": "COMPLETED"
  }'
```

### Delete a Task

```bash
curl -X DELETE http://localhost:8080/api/tasks/1
```

## Project Structure

```
src/
├── main/
│   ├── kotlin/com/example/taskmanager/
│   │   ├── controller/          # REST Controllers
│   │   ├── service/             # Business Logic
│   │   ├── repository/          # Data Access Layer
│   │   ├── model/               # Entities and DTOs
│   │   ├── exception/           # Exception Handling
│   │   └── config/              # Configuration Classes
│   └── resources/
│       ├── db/migration/        # Flyway Migrations
│       └── application.properties
└── test/                        # Test Files
```

## Error Handling

The API returns appropriate HTTP status codes and error messages:

- **400 Bad Request**: Validation errors
- **404 Not Found**: Task not found
- **500 Internal Server Error**: Server errors

### Error Response Format

```json
{
  "error": "Task with id 123 not found"
}
```

### Validation Error Format

```json
{
  "title": "Title is required",
  "dueDate": "Due date must be in the future"
}
```

## Learning Objectives

This project demonstrates:

- **Spring Boot** fundamentals
- **Kotlin** for backend development
- **JPA/Hibernate** for database operations
- **RESTful API** design principles
- **Docker** containerization
- **Database migrations** with Flyway
- **Exception handling** best practices
- **Validation** and error handling
- **Layered architecture** (Controller → Service → Repository)

## Contributing

1. Fork the repository
2. Create a feature branch
3. Make your changes
4. Test your changes
5. Submit a pull request

## License

This project is for educational purposes.
