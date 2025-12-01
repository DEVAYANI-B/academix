-- Active: 1764591940568@@127.0.0.1@3306@studentmanagementdb
CREATE DATABASE studentmanagementdb;
USE studentmanagementdb;

CREATE TABLE students(
    StudentId VARCHAR(255) NOT NULL PRIMARY KEY,
    Name VARCHAR(255) NOT NULL,
    Email VARCHAR(255) NOT NULL,
    Age INT NOT NULL

);

CREATE TABLE courses(
    CourseId VARCHAR(255) NOT NULL PRIMARY KEY,
    CourseName VARCHAR(255) NOT NULL,
    Department VARCHAR(255) NOT NULL
);

CREATE TABLE registrations(
    RegId INT NOT NULL AUTO_INCREMENT PRIMARY KEY ,
    StudentId VARCHAR(255) NOT NULL,
    CourseId VARCHAR(255) NOT NULL,
    FOREIGN KEY(StudentId) REFERENCES students(StudentId),
    FOREIGN KEY(CourseId) REFERENCES courses(CourseId)
);