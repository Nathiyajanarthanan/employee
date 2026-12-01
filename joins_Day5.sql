CREATE DATABASE join_practice;
USE join_practice;

CREATE TABLE Student (
    student_id INT PRIMARY KEY,
    student_name VARCHAR(50)
);

CREATE TABLE Course (
    course_id INT PRIMARY KEY,
    course_name VARCHAR(50),
    student_id INT
);

INSERT INTO Student VALUES
(1, 'Nathiya'),
(2, 'Priya'),
(3, 'Karthik'),
(4, 'Arun');

INSERT INTO Course VALUES
(101, 'Java', 1),
(102, 'Python', 2),
(103, 'SQL', 1),
(104, 'React', 3);

-- INNER JOIN
SELECT
    s.student_id,
    s.student_name,
    c.course_name
FROM Student s
INNER JOIN Course c
ON s.student_id = c.student_id;


CREATE TABLE Customer (
    customer_id INT PRIMARY KEY,
    customer_name VARCHAR(50)
);

CREATE TABLE CustomerOrders (
    order_id INT PRIMARY KEY,
    amount INT,
    customer_id INT
);

INSERT INTO Customer VALUES
(1, 'Nathiya'),
(2, 'Priya'),
(3, 'Karthik'),
(4, 'Arun');

INSERT INTO CustomerOrders VALUES
(101, 2000, 1),
(102, 3500, 2),
(103, 1500, 1);
TRUNCATE TABLE CustomerOrders;
INSERT INTO CustomerOrders VALUES
(101, 2000, 1),
(102, 3500, 2),
(103, 1500, 1);
SELECT * FROM CustomerOrders;

-- LEFT JOIN
SELECT
    c.customer_name,
    o.order_id,
    o.amount
FROM Customer c
LEFT JOIN CustomerOrders o
ON c.customer_id = o.customer_id;



CREATE TABLE Doctor (
    doctor_id INT PRIMARY KEY,
    doctor_name VARCHAR(50)
);

CREATE TABLE Appointment (
    appointment_id INT PRIMARY KEY,
    patient_name VARCHAR(50),
    doctor_id INT
);

INSERT INTO Doctor VALUES
(1, 'Dr. Kumar'),
(2, 'Dr. Priya'),
(3, 'Dr. Arun');

INSERT INTO Appointment VALUES
(101, 'Nathiya', 1),
(102, 'Karthik', 2),
(103, 'Divya', NULL);

-- RIGHT JOIN
SELECT
    d.doctor_name,
    a.appointment_id,
    a.patient_name
FROM Doctor d
RIGHT JOIN Appointment a
ON d.doctor_id = a.doctor_id;


CREATE TABLE Product (
    product_id INT PRIMARY KEY,
    product_name VARCHAR(50),
    supplier_id INT
);

CREATE TABLE Supplier (
    supplier_id INT PRIMARY KEY,
    supplier_name VARCHAR(50)
);

INSERT INTO Product VALUES
(1, 'Laptop', 101),
(2, 'Mouse', 102),
(3, 'Keyboard', NULL);

INSERT INTO Supplier VALUES
(101, 'ABC Suppliers'),
(102, 'XYZ Suppliers'),
(103, 'Global Suppliers');

SELECT * FROM Supplier;
-- FULL OUTER JOIN (MySQL alternative)
SELECT
    p.product_name,
    s.supplier_name
FROM Product p
LEFT JOIN Supplier s
ON p.supplier_id = s.supplier_id

UNION ALL

SELECT
    p.product_name,
    s.supplier_name
FROM Product p
RIGHT JOIN Supplier s
ON p.supplier_id = s.supplier_id
WHERE p.product_id IS NULL;


CREATE TABLE Employee (
    emp_id INT PRIMARY KEY,
    emp_name VARCHAR(50),
    dept_id INT
);

CREATE TABLE Department (
    dept_id INT PRIMARY KEY,
    dept_name VARCHAR(50)
);

CREATE TABLE Project (
    project_id INT PRIMARY KEY,
    project_name VARCHAR(50),
    dept_id INT
);

INSERT INTO Employee VALUES
(1, 'Nathiya', 101),
(2, 'Priya', 102),
(3, 'Karthik', 101),
(4, 'Arun', 103);

INSERT INTO Department VALUES
(101, 'IT'),
(102, 'HR'),
(103, 'Finance');

INSERT INTO Project VALUES
(201, 'Web Development', 101),
(202, 'Employee Portal', 102),
(203, 'Banking System', 103),
(204, 'Mobile Application', 101);

-- MULTIPLE JOIN
SELECT
    e.emp_id,
    e.emp_name,
    d.dept_name,
    p.project_name
FROM Employee e
INNER JOIN Department d
ON e.dept_id = d.dept_id

INNER JOIN Project p
ON d.dept_id = p.dept_id;