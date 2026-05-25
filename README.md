# Jira Like Task Management System

## Project Overview

Jira Like Task Management System is a Spring Boot backend application used to manage:

- Users
- Projects
- Tasks
- Comments
- Dashboard Metrics

This project provides REST APIs for task tracking and project management similar to Jira.

---

# Technologies Used

- Java 17
- Spring Boot 3
- Spring Data JPA
- Hibernate
- MySQL
- Maven
- Lombok
- Swagger OpenAPI
- Validation API

---

# Features

## User Management
- Create User
- Update User
- Delete User
- View Users

## Project Management
- Create Project
- Update Project
- Delete Project
- View Projects

## Task Management
- Create Task
- Assign Task
- Update Task
- Delete Task
- Search Tasks
- Filter Tasks

## Comments
- Add Comments to Tasks
- View Comments

## Dashboard
- Total Tasks
- Completed Tasks
- Pending Tasks

---

# Project Structure

```text
src/main/java/com/example/taskmanagement

├── controller
├── service
├── service/impl
├── repository
├── entity
├── dto
├── exception
├── enums
├── config
├── util
```

---

# Database Configuration

## Create Database

```sql
CREATE DATABASE taskdb;
```

---

# application.yml

```yaml
spring:
  application:
    name: taskmanagement

  datasource:
    url: jdbc:mysql://localhost:3306/taskdb
    username: root
    password: Nani123@
    driver-class-name: com.mysql.cj.jdbc.Driver

  jpa:
    hibernate:
      ddl-auto: update
    show-sql: true

server:
  port: 8080
```

---

# Run Project

## Clone Project

```bash
git clone https://github.com/your-username/jira-like-task-management-system.git
```

---

## Open Project

Import project into:

- Eclipse
- IntelliJ IDEA
- VS Code

---

## Run Application

Run:

```text
TaskmanagementApplication.java
```

---

# Swagger URL

```text
http://localhost:8080/swagger-ui/index.html
```

---

# API Endpoints

## User APIs

| Method | Endpoint |
|--------|-----------|
| POST | /users |
| GET | /users |
| GET | /users/{id} |
| PUT | /users/{id} |
| DELETE | /users/{id} |

---

## Project APIs

| Method | Endpoint |
|--------|-----------|
| POST | /projects |
| GET | /projects |
| GET | /projects/{id} |
| PUT | /projects/{id} |
| DELETE | /projects/{id} |

---

## Task APIs

| Method | Endpoint |
|--------|-----------|
| POST | /tasks |
| GET | /tasks/{id} |
| PUT | /tasks/{id} |
| DELETE | /tasks/{id} |

---

## Comment APIs

| Method | Endpoint |
|--------|-----------|
| POST | /comments/task/{taskId} |
| GET | /comments/task/{taskId} |

---

# Validation

Project uses Jakarta Validation:

- @NotBlank
- @NotNull
- @Email
- @Future

---

# Exception Handling

Global Exception Handling implemented using:

```java
@RestControllerAdvice
```

Custom Exceptions:
- ResourceNotFoundException
- BadRequestException
- DuplicateResourceException

---

# Swagger Integration

Swagger is used for API documentation and testing.

Dependency:

```xml
<dependency>
    <groupId>org.springdoc</groupId>
    <artifactId>
        springdoc-openapi-starter-webmvc-ui
    </artifactId>
    <version>2.5.0</version>
</dependency>
```

---

# Future Enhancements

- JWT Authentication
- Role Based Access
- Email Notifications
- File Attachments
- Task Deadlines

---

# Author

Swathi
