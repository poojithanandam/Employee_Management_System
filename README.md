# Employee Management System

A simple Employee Management REST API developed using Java, Spring Boot, Gradle, and MySQL.

## Technologies Used

- Java
- Spring Boot
- Spring Data JPA
- Gradle
- MySQL
- REST APIs
- Postman

## Features

- Add a new employee
- Get all employees
- Get employee details by ID
- Update employee details
- Delete an employee

## Project Architecture

The application follows a layered architecture:

- **Controller:** Handles HTTP requests.
- **Service:** Contains business logic.
- **Repository:** Handles database operations.
- **Entity:** Represents employee data.

## API Endpoints

| HTTP Method | Endpoint | Description |
|---|---|---|
| POST | `/api/v1/employees` | Add an employee |
| GET | `/api/v1/employees` | Get all employees |
| GET | `/api/v1/employees/{id}` | Get employee by ID |
| PUT | `/api/v1/employees/{id}` | Update employee |
| DELETE | `/api/v1/employees/{id}` | Delete employee |

## Database Configuration

This project uses MySQL.

Create a database:

```sql
CREATE DATABASE employees;
```

Configure your database credentials using environment variables:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/employees
spring.datasource.username=${USERNAME}
spring.datasource.password=${PASSWORD}
```

## How to Run the Project

1. Clone the repository:

```bash
git clone https://github.com/YOUR_USERNAME/employee-management-system.git
```

2. Open the project in VS Code.

3. Set your MySQL environment variables.

4. Run the application:

```bash
./gradlew bootRun
```

For Windows PowerShell:

```powershell
.\gradlew.bat bootRun
```

5. The application will start at:

```text
http://localhost:8080
```

## API Testing

The REST APIs can be tested using Postman.

## Author

Java Full Stack Developer

