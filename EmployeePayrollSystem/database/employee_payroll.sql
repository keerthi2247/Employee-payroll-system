CREATE DATABASE employee_payroll;
USE employee_payroll;

CREATE TABLE employees (
    id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100),
    department VARCHAR(50),
    basic_salary DOUBLE,
    email VARCHAR(100)
);

CREATE TABLE admin (
    username VARCHAR(50),
    password VARCHAR(50)
);

INSERT INTO admin VALUES ('admin', 'admin123');
