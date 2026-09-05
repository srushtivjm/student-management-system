# Student Management System

A Java-based Student Management System built using Spring Boot, Sping Data JPA, MySQL, and RES APIs.

This project provides a RESTful API for managing student records, including creating, viewing, updating, and deleting student information.

---

## Features

-Create a new student
-Get all students
-Update student information
-Delete a student
-Email validation
-Name validation
-MySQL database integration
-RESTful APIs
-Spring Data JPA
-Hibernate ORM

---

## Technologies Used

-Java 21
-Spring Boot 4.0.6
-Spring Web
-Spring Data JPA
-Hibernate
-MySQL 8.0
-Maven
-IntelliJ IDEA
Postman

---

## Project Structure

```text
studentManagementSystem
│
├── src
│   ├── main
│   │   ├── java
│   │   │   └── com.firstproject.studentmanagementsystem
│   │   │       ├── controller
│   │   │       │   └── StudentController.java
│   │   │       │
│   │   │       ├── entity
│   │   │       │   └── Student.java
│   │   │       │
│   │   │       ├── repository
│   │   │       │   └── StudentRepository.java
│   │   │       │
│   │   │       └── StudentManagementSystemApplication.java
│   │   │
│   │   └── resources
│   │       └── application.properties
│   │
│   └── test
│
├── pom.xml
├── README.md
├── mvnw
└── mvnw.cmd

