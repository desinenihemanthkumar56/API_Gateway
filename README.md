# 🧑‍💼 Employee Management REST API (Spring Boot)

A simple **Spring Boot REST API** mini project that demonstrates **CRUD operations** on an Employee entity using **Spring Boot, Spring Data JPA, and MySQL**.

This project is built for **learning, practice, and interview preparation**, and follows a clean **layered architecture**.

---

## 🚀 Features

- Create Employee
- Read Employee (By ID & All Records)
- Update Employee
- Delete Employee
- RESTful API design
- Centralized API response structure
- Exception handling
- MySQL database integration
- Postman-tested APIs
- Maven-based project
- IntelliJ IDEA compatible

---

## 🛠️ Tech Stack

- Java
- Spring Boot
- Spring Data JPA
- MySQL
- Maven
- Postman
- IntelliJ IDEA
- Git & GitHub

---

## 🧠 Learning Outcomes

1. REST API design using Spring Boot
2. CRUD operations with Spring Data JPA
3. DTO usage for request/response handling
4. Exception handling with `@ControllerAdvice`
5. Database integration using MySQL
6. Clean layered architecture (Controller → Service → Repository)

---

## 🧑‍💻 IDE & Tools Used

- IntelliJ IDEA
- Postman
- Git & GitHub
- Maven Wrapper
- MySQL

---

## 📌 API Endpoints (REST APIs)

This project exposes **RESTful APIs** to perform CRUD operations on Employee data.

### ➕ Create Employee
- **Method:** POST  
- **Endpoint:** `/api/v1/employee/save`  
- **Description:** Save a new employee

---

### 📄 Get All Employees
- **Method:** GET  
- **Endpoint:** `/api/v1/employee/all`  
- **Description:** Retrieve all employee records

---

### 🔍 Get Employee by ID
- **Method:** GET  
- **Endpoint:** `/api/v1/employee/get?id={id}`  
- **Description:** Retrieve an employee by ID

---

### ✏️ Update Employee
- **Method:** PUT  
- **Endpoint:** `/api/v1/employee/update`
