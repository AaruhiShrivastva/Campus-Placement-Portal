# 🎓 Campus Placement Portal

A **production-quality Full Stack Campus Placement Portal** built using **Spring Boot** and **MySQL**. This application streamlines the campus recruitment process by providing a centralized platform for **Students**, **Recruiters**, and **Administrators** to manage placements efficiently.

---

## 📌 Project Overview

The Campus Placement Portal simplifies the placement process by enabling:

- Students to create profiles, upload resumes, and apply for jobs.
- Recruiters to post job opportunities and manage applicants.
- Administrators to oversee the entire placement process and generate reports.

This project is being developed using **industry-standard architecture**, following best practices of **Spring Boot**, **REST APIs**, **JWT Authentication**, and **MVC Design Pattern**.

---

## 🚀 Tech Stack

### Backend
- Java 21
- Spring Boot
- Spring MVC
- Spring Data JPA (Hibernate)
- Spring Security
- JWT Authentication
- Maven

### Frontend
- HTML5
- CSS3
- Bootstrap 5
- JavaScript (Vanilla)

### Database
- MySQL

### Tools
- IntelliJ IDEA
- Postman
- Git
- GitHub
- Swagger/OpenAPI

---

## ✨ Features

### 👨‍🎓 Student Module
- Student Registration & Login
- Profile Management
- Resume Upload
- View Eligible Companies
- Apply for Jobs
- Track Application Status
- Dashboard

### 🏢 Recruiter Module
- Recruiter Login
- Company Profile Management
- Post Job Openings
- View Applicants
- Shortlist Candidates
- Schedule Interviews

### 👨‍💼 Admin Module
- Manage Students
- Manage Recruiters
- Manage Companies
- Placement Reports
- Placement Analytics Dashboard
- User Management

### 🔒 Security
- JWT Authentication
- Spring Security
- Password Encryption (BCrypt)
- Role-Based Authorization

### 📊 Additional Features
- Search & Filtering
- Pagination
- Global Exception Handling
- Input Validation
- Swagger API Documentation
- RESTful APIs

---

## 📂 Project Structure

```
backend/
│
├── src/
│   ├── main/
│   │   ├── java/com/placement/portal/
│   │   │
│   │   ├── controller/
│   │   ├── service/
│   │   ├── service/impl/
│   │   ├── repository/
│   │   ├── entity/
│   │   ├── dto/
│   │   ├── mapper/
│   │   ├── security/
│   │   ├── config/
│   │   ├── exception/
│   │   ├── util/
│   │   ├── constants/
│   │   └── enums/
│   │
│   └── resources/
│       ├── application.properties
│       └── application-dev.properties
│
└── pom.xml
```

---

## 🗄️ Database Design

The project includes the following entities:

- Student
- Recruiter
- Company
- Job
- Application
- Resume
- Interview
- Admin

Relationships are implemented using JPA annotations and normalized database design.

---

## 📡 REST API

Example Endpoint

```
GET /api/health
```

Response

```json
{
  "success": true,
  "message": "Campus Placement Portal is running!",
  "data": {
    "status": "UP"
  }
}
```

---

## 🔐 Authentication Flow

- User Login
- JWT Token Generation
- Token Validation
- Role-Based Access Control
- Secure API Endpoints

---

## 🛠️ Installation

### Clone Repository

```bash
git clone https://github.com/AaruhiShrivastva/Campus-Placement-Portal.git
```

### Navigate to Project

```bash
cd Campus-Placement-Portal
```

### Configure Database

Update:

```
src/main/resources/application.properties
```

Example:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/campus_placement_db
spring.datasource.username=root
spring.datasource.password=your_password
```

### Run Project

```bash
mvn spring-boot:run
```

Application runs at:

```
http://localhost:8080
```

Swagger UI:

```
http://localhost:8080/swagger-ui.html
```

---

## 🧪 Testing

API testing is performed using **Postman**.

Future improvements include:

- Unit Testing
- Integration Testing
- JaCoCo Code Coverage

---

## 📅 Development Roadmap

- ✅ Phase 1 – Spring Boot Setup & REST API
- ⏳ Phase 2 – MySQL Integration & CRUD
- ⏳ Phase 3 – Authentication & JWT
- ⏳ Phase 4 – Student Module
- ⏳ Phase 5 – Recruiter Module
- ⏳ Phase 6 – Admin Module
- ⏳ Phase 7 – Resume Upload
- ⏳ Phase 8 – Search, Pagination & Filtering
- ⏳ Phase 9 – Testing & Deployment

---

## 📈 Future Enhancements

- Email Notifications
- Placement Recommendation System
- Interview Reminder Emails
- Dashboard Analytics
- Docker Deployment
- Cloud Deployment
- Resume Parsing
- AI-based Skill Matching

---

## 🤝 Contributing

Contributions, suggestions, and feedback are welcome.

Feel free to fork the repository and submit a pull request.

---

## 👩‍💻 Author

**Aaruhi**

GitHub: https://github.com/AaruhiShrivastva

---

## ⭐ Support

If you found this project helpful, consider giving it a **Star ⭐** on GitHub.
