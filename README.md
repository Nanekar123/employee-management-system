# Employee Management System

This is a backend application built using **Spring Boot**, **Spring Data JPA**, and **MySQL** to manage employees, departments, and manager relationships.

---

## 🚀 Technologies Used

- Java 17
- Spring Boot
- Spring Data JPA
- Hibernate
- MySQL
- Maven

---

## 📌 Features

- Create Employee
- Get All Employees
- Get Employee by ID
- Delete Employee
- Manage Department relationships
- Assign Manager to Employee
- Fetch employee details with Department and Manager name using DTO projection
- Business rule: When deleting a manager, subordinates' manager is set to NULL

---

## 🏗 Project Architecture

The project follows layered architecture:

Client  
→ Controller  
→ Service  
→ Repository  
→ Database  

- **Controller**: Handles REST APIs  
- **Service**: Contains business logic  
- **Repository**: Database operations  
- **Entity**: Database models  
- **DTO**: Custom response object  

---

## ⚙️ How to Run the Project

### 1️⃣ Clone the Repository

