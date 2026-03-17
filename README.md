# 📓 Journal App - Spring Boot Backend

A backend application built using Java and Spring Boot that allows users to create, manage, and organize personal journal entries securely.

---

## 🚀 Features

### 👤 User Management
- User registration
- Secure login (can be extended with JWT)
- User-specific journal entries

### 📝 Journal Module
- Create journal entry
- View all entries
- Update entry
- Delete entry

### 🔒 Security (Optional/Extendable)
- Basic authentication / JWT-ready structure
- User-specific data isolation

### 📄 Additional Features
- RESTful API design
- Input validation
- Exception handling
- Clean layered architecture

---

## 🧱 Tech Stack

- Java 17
- Spring Boot
- Spring Web
- Spring Data JPA
- MySQL
- Maven
- Lombok

---

## 📡 API Endpoints

### 👤 User
- `POST /api/users/register`
- `POST /api/users/login`

### 📝 Journal
- `POST /api/journals`
- `GET /api/journals`
- `GET /api/journals/{id}`
- `PUT /api/journals/{id}`
- `DELETE /api/journals/{id}`
