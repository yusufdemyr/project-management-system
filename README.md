# Corporate Task & Project Management System (Mini Jira)

A full-stack Project Management application built with **Java (Spring Boot)** and **Next.js**, designed to demonstrate enterprise-grade architecture and modern web development practices.


## 🚀 Features

- **User Authentication**: Secure Login & Registration using JWT (JSON Web Tokens).
- **Project Management**: Create, View, and Delete projects.
- **Task Board**: Kanban-style task management (TODO, IN PROGRESS, DONE).
- **Role-Based Access**: Security middleware handling ownership and permissions.
- **Modern UI**: Built with Next.js 14, Tailwind CSS, and Shadcn/ui principles.

## 🛠 Technology Stack

### Backend
- **Java 17**
- **Spring Boot 3.2** (Web, Data JPA, Security, Validation)
- **MySQL 8.0**
- **Lombok**
- **Swagger / OpenAPI** (Documentation)

### Frontend
- **Next.js 14** (App Router)
- **React 18**
- **Tailwind CSS**
- **Axios** (Integrated Service Layer)
- **Lucide React** (Icons)

## 🏗 Architecture

The project follows a **Monorepo** structure:
- `backend/`: Spring Boot Maven project.
- `frontend/`: Next.js Node project.
- `docker-compose.yml`: Orchestration for Database.

## ⚙️ Setup & Installation

### Prerequisites
- Docker & Docker Compose
- Java 17+
- Node.js 18+
- Maven 3.8+

### Quick Start (Docker Database)

1.  **Clone the repository**
    ```bash
    git clone https://github.com/yourusername/project-management-system.git
    cd project-management-system
    ```

2.  **Start MySQL Database**
    ```bash
    docker-compose up -d
    ```

3.  **Run Backend**
    ```bash
    cd backend
    mvn -N wrapper:wrapper
    ./mvnw spring-boot:run
    ```
    *Backend will start on `http://localhost:8080`*

4.  **Run Frontend**
    ```bash
    cd frontend
    pnpm install
    pnpm run dev
    ```
    *Frontend will start on `http://localhost:3000`*

## 📚 API Documentation

Once the backend is running, access the interactive Swagger UI:

👉 **[http://localhost:8080/swagger-ui.html](http://localhost:8080/swagger-ui.html)**

### Key Endpoints
- `POST /api/auth/login`: Authenticate user.
- `POST /api/auth/register`: Create account.
- `GET /api/projects`: List distinct projects.
- `POST /api/tasks`: Add task to board.

## 🛡 Security & Best Practices
- **Global Exception Handling**: Centralized `@ControllerAdvice`.
- **Stateless Auth**: JWT implementation with custom Filters.
- **Strict Validation**: DTO level `@Valid` constraints.
- **Responsive Design**: Mobile-first UI with Tailwind.

---
*Developed as a Technical Case Study.*
