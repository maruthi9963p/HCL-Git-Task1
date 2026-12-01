CREATE DATABASE HCL_SQL_Assessment;

USE HCL_SQL_Assessment;
CREATE TABLE Department (
    Department_ID INT PRIMARY KEY,
    Department_Name VARCHAR(50) NOT NULL UNIQUE
);
CREATE TABLE Employee (
    Employee_ID INT PRIMARY KEY,
    Employee_Name VARCHAR(50) NOT NULL,
    Department_ID INT,
    Salary DECIMAL(10,2) CHECK (Salary > 0),
    City VARCHAR(50),

    FOREIGN KEY (Department_ID)
    REFERENCES Department(Department_ID)
);
SHOW TABLES;
DESC Department;
DESC Employee;