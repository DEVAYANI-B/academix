📘 Student Course Registration System

A simple Java + MySQL console application built with a clean layered architecture.
The system allows users to manage students, courses, and registrations with full CRUD operations along with search, filter, and sorting functionalities.

🚀 Overview

This project is designed as a practice case-study for Java + JDBC + SQL based assessments.
It follows a production-style structure with:

Models (Entities)

Repository Layer (JDBC + SQL)

Service Layer (Business Logic)

Console UI (Main Menu)

The goal is to simulate how a real backend application handles data flow from UI → Service → Repository → Database.

✨ Features
👨‍🎓 Student Module

Add a new student

View student by ID

View all students

Update student

Delete student

Search by student name

Filter by age

Sort by name / age

📚 Course Module

Add new course

View course by ID

View all courses

Update course

Delete course

Search by course name

Filter by department

📝 Registration Module

Register student to a course

View registration by ID

View all registrations

Update registration

Delete registration

View by Student ID

View by Course ID

🏗️ Project Structure (Layered Architecture)
src/main/java/
│
├── model/
│     ├── Student.java
│     ├── Course.java
│     └── Registration.java
│
├── repository/
│     ├── StudentRepository.java
│     ├── StudentRepositoryImpl.java
│     ├── CourseRepository.java
│     ├── CourseRepositoryImpl.java
│     ├── RegistrationRepository.java
│     └── RegistrationRepositoryImpl.java
│
├── service/
│     ├── StudentService.java
│     ├── StudentServiceImpl.java
│     ├── CourseService.java
│     ├── CourseServiceImpl.java
│     ├── RegistrationService.java
│     └── RegistrationServiceImpl.java
│
├── util/
│     └── DBConnection.java
│
└── Main.java

✔ Model Layer

Simple POJOs representing database entities.

✔ Repository Layer

Contains all SQL + JDBC operations (CRUD).

✔ Service Layer

Implements business logic like filtering, searching, sorting, and data validation.

✔ Presentation Layer

A clean console-based interactive menu for the user.

🗄️ Database Schema
CREATE DATABASE smsdb;
USE smsdb;

CREATE TABLE students(
    StudentId VARCHAR(255) PRIMARY KEY,
    Name VARCHAR(255),
    Email VARCHAR(255),
    Age INT
);

CREATE TABLE courses(
    CourseId VARCHAR(255) PRIMARY KEY,
    CourseName VARCHAR(255),
    Department VARCHAR(255)
);

CREATE TABLE registrations(
    RegId INT AUTO_INCREMENT PRIMARY KEY,
    StudentId VARCHAR(255),
    CourseId VARCHAR(255),
    FOREIGN KEY(StudentId) REFERENCES students(StudentId),
    FOREIGN KEY(CourseId) REFERENCES courses(CourseId)
);

⚙️ Setup & Installation
1️⃣ Install MySQL

Ensure MySQL Server is installed and running on port 3306.

2️⃣ Create the Database

Run the SQL schema in:

MySQL Workbench

MySQL CLI

VS Code MySQL Extension

3️⃣ Add MySQL Connector JAR

Download MySQL Connector/J and place the .jar file inside:

/lib


Then add it to your Java Build Path.

4️⃣ Configure DBConnection

Update your MySQL credentials:

private static final String URL = "jdbc:mysql://localhost:3306/smsdb";
private static final String USER = "root";
private static final String PASS = "yourpassword";

▶️ How to Run the Application

From VS Code terminal:

javac -d bin src/main/java/**/*.java
java -cp "bin;lib/mysql-connector-j-x.x.x.jar" Main


Or simply run Main.java directly using VS Code Run button.

🧰 Tools & Technologies
Component	Technology
Language	Java (Core Java)
Database	MySQL
Driver	MySQL Connector/J
Architecture	Layered MVC
IDE	VS Code / IntelliJ / Eclipse
Data Access	JDBC
