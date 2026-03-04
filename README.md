# HR Portal Backend 🚀

A production-ready HR Management System built using Spring Boot.

This project follows a professional Git branching strategy and modular architecture for scalability and maintainability.

---

## 📌 Project Status

| Module         | Status         |
| -------------- | -------------- |
| Authentication | ✅ Completed    |
| Attendance     | 🚧 In Progress |
| Leave          | ⏳ Planned      |
| Payroll        | ⏳ Planned      |

---

## 🏗 Branching Strategy

This project follows a structured Git workflow:

* **main** → Production-ready code
* **develop** → Integration branch
* **feature/auth** → Authentication module
* **feature/attendance** → Attendance module
* **feature/leave** → Leave module

Flow:
feature → develop → main

---

## 🔐 Authentication Module (Completed)

Features:

* User Registration
* Login with JWT Authentication
* OAuth2 Login (Google)
* Role-based Authorization
* Secure Password Encryption
* Environment-based Secret Configuration

Security:

* JWT Token-based authentication
* OAuth2 Client integration
* Secrets managed via environment variables
* `.env` excluded from version control

---

## 📍 Attendance Module (Upcoming)

Planned Features:

* Employee Check-in / Check-out
* Geofencing validation
* Location-based attendance verification
* Monthly attendance summary
* Weekend and holiday handling

---

## 📅 Leave Module (Planned)

Planned Features:

* Leave request creation
* Leave approval workflow
* Leave balance tracking
* Holiday management
* Monthly leave reports

---

## 🛠 Tech Stack

* Java 21
* Spring Boot
* Spring Security
* JWT
* OAuth2
* MySQL
* Maven
* Git

---

## ⚙️ Setup Instructions

1. Clone the repository
2. Configure environment variables
3. Run the application using Maven

```bash
mvn clean install
mvn spring-boot:run
```

---

## 🔒 Security Note

Sensitive information such as OAuth Client Secret and JWT secrets are NOT stored in the repository.

Environment variables are used for secure configuration.

---

## 🚀 Future Enhancements

* Microservices architecture
* API Gateway
* Eureka Service Discovery
* Docker & Kubernetes deployment
* CI/CD Integration
* Notification system (Email/SMS)

---

## 👨‍💻 Author

Sriram
Backend Developer | Java & Spring Boot

---

This project is actively being developed and structured using enterprise-level best practices.
