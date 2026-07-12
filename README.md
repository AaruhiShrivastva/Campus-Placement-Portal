# 🎓 Campus Placement Portal (API Backend Engine)

A production-quality **Full Stack Campus Placement Portal API** built using **Spring Boot**, **Spring Security**, **Hibernate**, and **MySQL/H2**. This backend service provides the core engine to streamline the campus recruitment process, handling operations for **Students**, **Recruiters**, and **Administrators**.

---

## 📌 Project Overview

The Campus Placement Portal is designed to digitize and centralize the university recruitment workflow. It provides APIs to manage student profiles, resumes, job postings, job applications, and interview scheduling.

The codebase is built following industry-standard software engineering practices:
- **Layered Architecture**: Decoupled Controller, Service, and Repository layers.
- **RESTful Design**: Standard JSON responses, resource-oriented endpoints, and global exception handling.
- **Type-safe DTO Mapping**: MapStruct is utilized for automated Entity-to-DTO conversion.
- **Zero-Setup Default Build**: Automatically boots with an H2 in-memory database configuration for easy local testing, with simple configurations to toggle MySQL.

---

## 🏗️ System Architecture & Design

The backend uses a standard layered MVC pattern. The flow of data is decoupled using DTOs (Data Transfer Objects) mapping between the DB entity layer and the API layer.

### Architecture Components
```mermaid
graph TD
    subgraph Client Application
        A[Frontend App / API Client]
    end

    subgraph Spring Boot Backend Engine
        B[REST Controllers]
        C[Service Layer]
        D[Repository Layer]
        E[Security Layer]
        F[Global Exception Handler]
    end

    subgraph Database Layer
        G[(H2 In-Memory / MySQL)]
    end

    A -->|REST API Calls JSON| B
    B -->|Calls| C
    C -->|Queries| D
    D -->|Persists| G
    B -.->|Secured by| E
    E -.->|Authenticates| B
    F -.->|Wraps Errors| B
```

### Entity Relationship Diagram (ERD)
The database structure consists of eight core entities normalized to handle student credentials, recruiter companies, job postings, applications, and scheduled interviews:
```mermaid
erDiagram
    USER ||--|| STUDENT : "associated role STUDENT"
    USER ||--|| RECRUITER : "associated role RECRUITER"
    STUDENT ||--o{ APPLICATION : "submits"
    STUDENT ||--o{ RESUME : "has uploaded"
    RECRUITER }|--|| COMPANY : "belongs to"
    COMPANY ||--o{ JOB : "posts"
    JOB ||--o{ APPLICATION : "receives"
    APPLICATION ||--o{ INTERVIEW : "schedules"
```

---

## 🔄 Recruitment Workflow

The sequential recruitment process is handled through the backend via REST endpoints, proceeding from job posting to candidate application, shortlisting, and scheduling interviews:

```mermaid
sequenceDiagram
    autonumber
    actor Student
    actor Recruiter
    participant System as Portal Backend API
    participant DB as Database (H2/MySQL)

    Recruiter->>System: Register & Login (creates Recruiter profile & ties to Company)
    System->>DB: Save Recruiter profile
    Recruiter->>System: Post Job Opening (Title, description, requirements)
    System->>DB: Save Job Details (Status: ACTIVE)

    Student->>System: Register & Login
    System->>DB: Save Student Profile
    Student->>System: Save Resume Metadata (Title, file URL)
    System->>DB: Save Resume Details
    Student->>System: Apply for Job (Submit application with cover letter & resume reference)
    System->>DB: Save Application (Status: APPLIED)

    Recruiter->>System: View Job Applicants
    System->>DB: Query Applications for Job
    System-->>Recruiter: List Applicants DTOs
    Recruiter->>System: Update Application Status (Status: SHORTLISTED)
    System->>DB: Save updated Application Status
    Recruiter->>System: Schedule Interview (Time, Mode/Location)
    System->>DB: Create Interview Record (Status: SCHEDULED)

    Student->>System: Track Application Status
    System->>DB: Query Student Applications & Interviews
    System-->>Student: Display Status
```

---

## 🚀 Technology Stack

- **Language**: Java 25 (SDK 25 bytecode compatibility)
- **Framework**: Spring Boot 3.x
  - **Spring Web** (REST API controllers)
  - **Spring Security** (Authentication and security configurations)
  - **Spring Data JPA** (Repository pattern and database queries)
- **Database**: H2 In-Memory Database (Development Default) & MySQL (Production Driver included)
- **Mapping & Boilerplate**: Lombok & MapStruct (Compile-time code generators)
- **Documentation**: Springdoc OpenAPI / Swagger UI
- **Testing**: JUnit 5, Spring Boot Test, Mockito (Integration Tests implemented)

---

## 📅 Development Roadmap & Feature Status

To build trust and provide transparency, here is the current implementation status of each module based on the active codebase. 

### 👨‍🎓 Student Module
- **✅ Student Registration & Auth**: Fully implemented in authentication service.
- **✅ Profile CRUD**: Manage and update student profile parameters.
- **✅ Browse & Search Jobs**: Pagination and custom filtering by type, status, and search query.
- **✅ Apply for Jobs**: Create application linked with specific resume references and cover letters.
- **✅ Application Status Tracking**: Fetch student applications with pagination.
- **🚧 Resume Upload**: Metadata and document URL upload API is ✅ functional. Native multipart file storage on filesystem/AWS S3 is 🚧 in progress.
- **🚧 Student Dashboard UI**: 🚧 Not implemented (Backend API only).

### 🏢 Recruiter Module
- **✅ Recruiter Registration**: Register recruiter accounts linked with a registered company ID.
- **✅ Company Management**: Endpoints for creating and editing company details.
- **✅ Post Job Opportunities**: Fully implemented endpoints for creating, updating, and closing job postings.
- **✅ View Applicants**: Retrieve applicants for a specific job posting.
- **✅ Shortlist Candidates**: Status update endpoint on applications (`APPLIED`, `SHORTLISTED`, `ACCEPTED`, `REJECTED`).
- **✅ Schedule Interviews**: Create interviews and add post-interview feedback and ratings.
- **🚧 Recruiter Dashboard UI**: 🚧 Not implemented (Backend API only).

### 👨‍💼 Admin Module
- **🚧 Admin Management Console**: Administrative overrides for deleting companies, deleting jobs, or registering entities are ✅ available in respective resource controllers. Dedicated system monitoring dashboard endpoints are 🚧 in progress.
- **⏳ Placement Reports**: Automated CSV/PDF report generation is ⏳ planned.
- **⏳ Analytics & Visual Dashboards**: Custom charts showing application and placement trends are ⏳ planned.

### 🔒 Security & Core Architecture
- **✅ Password Encryption**: Storing passwords securely in the database using BCrypt hashing.
- **✅ JWT Token Generation**: Fully implemented JWT provider that creates signed compact tokens on registration and login.
- **🚧 Spring Security Interception**: Spring Security is configured. For easy development flow in Phase 1, `SecurityConfig` is set to a permissive mode (`permitAll`). Injecting the JWT verification filter to protect non-auth endpoints is 🚧 in progress.
- **✅ Pagination**: All collection endpoints return a page wrapper (`org.springframework.data.domain.Page`).
- **✅ Global Exception Handling**: `@RestControllerAdvice` translates entity exceptions into readable API errors.
- **✅ API Documentation**: Swagger/OpenAPI annotations document all endpoints.

---

## 📡 REST API Documentation

All REST APIs return a consistent generic JSON response wrapper `ApiResponse<T>`:
```json
{
  "success": true,
  "message": "Operation description",
  "data": { ... },
  "timestamp": "2026-07-12T15:20:00"
}
```

### Core API Endpoints

#### 🔑 Authentication
| Method | Endpoint | Description | Status |
| :--- | :--- | :--- | :--- |
| `POST` | `/api/auth/register/student` | Register a new student user | ✅ Implemented |
| `POST` | `/api/auth/register/recruiter` | Register a recruiter user (tied to Company) | ✅ Implemented |
| `POST` | `/api/auth/login` | Authenticate user credentials and return JWT token | ✅ Implemented |

#### 🎓 Students
| Method | Endpoint | Description | Status |
| :--- | :--- | :--- | :--- |
| `GET` | `/api/students/{id}` | Retrieve a student profile by ID | ✅ Implemented |
| `GET` | `/api/students` | Get paginated list of all students | ✅ Implemented |
| `GET` | `/api/students/search` | Filter students by department, CGPA, graduation year | ✅ Implemented |
| `PUT` | `/api/students/{id}` | Update student details | ✅ Implemented |
| `DELETE` | `/api/students/{id}` | Delete student profile | ✅ Implemented |

#### 🏢 Companies
| Method | Endpoint | Description | Status |
| :--- | :--- | :--- | :--- |
| `POST` | `/api/companies` | Create a new company profile | ✅ Implemented |
| `GET` | `/api/companies/{id}` | Retrieve company information by ID | ✅ Implemented |
| `GET` | `/api/companies` | Get paginated list of companies | ✅ Implemented |
| `PUT` | `/api/companies/{id}` | Update company info | ✅ Implemented |
| `DELETE` | `/api/companies/{id}` | Delete company profile | ✅ Implemented |

#### 💼 Jobs
| Method | Endpoint | Description | Status |
| :--- | :--- | :--- | :--- |
| `POST` | `/api/jobs` | Post a new job opportunity | ✅ Implemented |
| `GET` | `/api/jobs/{id}` | Get job details by ID | ✅ Implemented |
| `GET` | `/api/jobs` | List all jobs with pagination | ✅ Implemented |
| `GET` | `/api/jobs/search` | Search jobs with filters (status, type, location, title) | ✅ Implemented |
| `GET` | `/api/jobs/active` | Get active jobs list | ✅ Implemented |
| `PUT` | `/api/jobs/{id}` | Update job posting | ✅ Implemented |
| `PUT` | `/api/jobs/{id}/close` | Close job posting | ✅ Implemented |
| `DELETE` | `/api/jobs/{id}` | Delete job posting | ✅ Implemented |

#### 📝 Applications
| Method | Endpoint | Description | Status |
| :--- | :--- | :--- | :--- |
| `POST` | `/api/applications` | Apply for a job | ✅ Implemented |
| `GET` | `/api/applications/{id}` | Get details of a job application | ✅ Implemented |
| `GET` | `/api/applications` | Get all applications (paginated) | ✅ Implemented |
| `GET` | `/api/applications/student/{id}`| Fetch applications submitted by a student | ✅ Implemented |
| `GET` | `/api/applications/job/{id}` | Get all applications for a specific job | ✅ Implemented |
| `PUT` | `/api/applications/{id}/status` | Update application status | ✅ Implemented |
| `DELETE` | `/api/applications/{id}` | Withdraw/Delete application | ✅ Implemented |

#### 📅 Interviews
| Method | Endpoint | Description | Status |
| :--- | :--- | :--- | :--- |
| `POST` | `/api/interviews` | Schedule a new interview for an application | ✅ Implemented |
| `GET` | `/api/interviews/{id}` | Retrieve interview details | ✅ Implemented |
| `GET` | `/api/interviews/student/{id}` | Get scheduled interviews for a student | ✅ Implemented |
| `PUT` | `/api/interviews/{id}/feedback`| Post feedback and interview ratings | ✅ Implemented |
| `PUT` | `/api/interviews/{id}/complete`| Complete interview | ✅ Implemented |
| `DELETE` | `/api/interviews/{id}` | Cancel/Delete interview | ✅ Implemented |

#### 📄 Resumes
| Method | Endpoint | Description | Status |
| :--- | :--- | :--- | :--- |
| `POST` | `/api/resumes` | Save resume metadata & file URL | ✅ Implemented |
| `GET` | `/api/resumes/{id}` | Get resume by ID | ✅ Implemented |
| `GET` | `/api/resumes/student/{id}` | List all resumes uploaded by a student | ✅ Implemented |
| `PUT` | `/api/resumes/{id}/set-default`| Mark a specific resume as default | ✅ Implemented |
| `DELETE` | `/api/resumes/{id}` | Delete resume | ✅ Implemented |

#### 🔍 Health check
| Method | Endpoint | Description | Status |
| :--- | :--- | :--- | :--- |
| `GET` | `/api/health` | Smoke test to verify API status | ✅ Implemented |

---

## 🛠️ Setup & Local Installation

### Prerequisites
- **JDK**: Java 25 installed and configured on your system path.
- **Maven**: Maven wrapper is bundled within the directory, eliminating the need to install Maven globally.

### 1. Clone & Navigate to Project
```bash
git clone https://github.com/AaruhiShrivastva/Campus-Placement-Portal.git
cd Campus-Placement-Portal/backend
```

### 2. Configure Database
By default, the application runs using the **H2 In-Memory Database** with the console enabled for zero-setup local execution.

To transition to a persistent **MySQL Database**:
1. Open the [application.properties](file:///c:/Users/aaruh/Desktop/Campus_Placement_Portal/backend/src/main/resources/application.properties) file.
2. Comment out the H2 settings and uncomment the MySQL section:
   ```properties
   # Configure MySQL Database Settings
   spring.datasource.url=jdbc:mysql://localhost:3306/campus_placement_db?createDatabaseIfNotExist=true&serverTimezone=Asia/Kolkata
   spring.datasource.username=your_mysql_username
   spring.datasource.password=your_mysql_password
   spring.datasource.driver-class-name=com.mysql.cj.jdbc.Driver
   spring.jpa.database-platform=org.hibernate.dialect.MySQLDialect
   ```

### 3. Build & Run Application
Use the provided Maven wrapper to clean, compile, and run the service.

On Windows:
```powershell
./mvnw.cmd spring-boot:run
```
On Linux/macOS:
```bash
./mvnw spring-boot:run
```

Once running, verify backend health:
- Health Endpoint: [http://localhost:8080/api/health](http://localhost:8080/api/health)
- Swagger API Docs: [http://localhost:8080/swagger-ui.html](http://localhost:8080/swagger-ui.html)
- H2 Console: [http://localhost:8080/h2-console](http://localhost:8080/h2-console) (JDBC URL: `jdbc:h2:mem:campus_placement_db`, User: `sa`, Password: leave blank)

---

## 🧪 Testing

The backend includes service-layer integration tests for core modules.
To run the test suite:
```powershell
./mvnw.cmd test
```

Currently implemented test classes include:
- `ApplicationServiceIntegrationTest`: Tests job applications flow and validation.
- `CompanyServiceIntegrationTest`: Tests company profile CRUD logic.
- `JobServiceIntegrationTest`: Tests job postings search and closures.
- `ResumeServiceIntegrationTest`: Tests default resume updates and limits.
- `StudentServiceIntegrationTest`: Tests student profiles query logic.
- `UserServiceIntegrationTest`: Tests user creation, password encoding, and registration roles.

---

## 🤝 Contributing

Contributions, suggestions, and feedback are welcome. Feel free to fork the repository and submit a pull request.
