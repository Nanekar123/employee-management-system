# 🚀 Employee Management System

A Backend REST API application built using **Spring Boot**, **Spring Data JPA**, and **MySQL** to manage Employees, Departments, and Manager relationships.

This project demonstrates real-world backend development concepts including layered architecture, DTO projections, business rules, and relational mappings.

---

## 📌 Project Overview

The Employee Management System allows:

- Creating employees
- Managing departments
- Assigning managers
- Viewing employee details with department and manager name
- Handling manager deletion logic properly

When a manager is deleted, all subordinates' manager fields are automatically set to NULL (Business Rule Implementation).

---

## 🛠 Technologies Used

- Java 17
- Spring Boot
- Spring Data JPA
- Hibernate
- MySQL
- Maven
- REST APIs

---

## 🏗 Project Architecture

This project follows **Layered Architecture**:

Client  
→ Controller  
→ Service  
→ Repository  
→ Database  

### Layers Explained:

- **Controller Layer** → Handles HTTP requests & responses
- **Service Layer** → Contains business logic
- **Repository Layer** → Handles database operations using JPA
- **Entity Layer** → Database models
- **DTO Layer** → Custom response projection

---

## 📂 Project Structure


---

## 📌 Features

- ✅ Create Employee
- ✅ Get All Employees
- ✅ Get Employee By ID
- ✅ Delete Employee
- ✅ Assign Manager
- ✅ Department Relationship Mapping
- ✅ Custom DTO Projection
- ✅ Business Rule: Manager delete handling
- ✅ RESTful API structure

---

## 🔗 API Endpoints

### Create Employee

### Get All Employees

### Get Employee By ID

### Delete Employee

### Get Employee Details (Department + Manager Name)

---

## 📄 Sample API Response

```json
[
  {
    "id": 1,
    "firstName": "Amit",
    "lastName": "Kumar",
    "email": "amit@gmail.com",
    "departmentName": "IT",
    "managerName": null
  },
  {
    "id": 2,
    "firstName": "Rahul",
    "lastName": "Sharma",
    "email": "rahul@gmail.com",
    "departmentName": "IT",
    "managerName": "Amit Kumar"
  }
]
