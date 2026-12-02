CREATE DATABASE normalization_practice;

USE normalization_practice;

CREATE TABLE Student (
    student_id INT PRIMARY KEY,
    student_name VARCHAR(50),
    dept_id INT,
    dept_name VARCHAR(50)
);
INSERT INTO Student VALUES
(1, 'Nathiya', 101, 'AIDS'),
(2, 'Priya', 102, 'CSE'),
(3, 'Karthik', 101, 'AIDS'),
(4, 'Arun', 103, 'ECE');
SELECT * FROM Student;

CREATE TABLE Department (
    dept_id INT PRIMARY KEY,
    dept_name VARCHAR(50)
);
CREATE TABLE Student_3NF (
    student_id INT PRIMARY KEY,
    student_name VARCHAR(50),
    dept_id INT,
    FOREIGN KEY (dept_id) REFERENCES Department(dept_id)
);
INSERT INTO Department VALUES
(101, 'AIDS'),
(102, 'CSE'),
(103, 'ECE');

INSERT INTO Student_3NF VALUES
(1, 'Nathiya', 101),
(2, 'Priya', 102),
(3, 'Karthik', 101),
(4, 'Arun', 103);

SELECT
    s.student_id,
    s.student_name,
    d.dept_name
FROM Student_3NF s
INNER JOIN Department d
ON s.dept_id = d.dept_id;





CREATE TABLE Student_Course (
    student_name VARCHAR(50),
    course_name VARCHAR(50),
    instructor_name VARCHAR(50),
    PRIMARY KEY (student_name, course_name)
);

INSERT INTO Student_Course VALUES
('Nathiya', 'Java', 'Kumar'),
('Priya', 'Python', 'Ravi'),
('Karthik', 'Java', 'Kumar'),
('Arun', 'Python', 'Ravi');

SELECT * FROM Student_Course;

CREATE TABLE Instructor_Course (
    instructor_name VARCHAR(50) PRIMARY KEY,
    course_name VARCHAR(50)
);
CREATE TABLE Student_Instructor (
    student_name VARCHAR(50),
    instructor_name VARCHAR(50),
    PRIMARY KEY (student_name, instructor_name),
    FOREIGN KEY (instructor_name)
    REFERENCES Instructor_Course(instructor_name)
);

INSERT INTO Instructor_Course VALUES
('Kumar', 'Java'),
('Ravi', 'Python');

INSERT INTO Student_Instructor VALUES
('Nathiya', 'Kumar'),
('Priya', 'Ravi'),
('Karthik', 'Kumar'),
('Arun', 'Ravi');

SELECT
    si.student_name,
    ic.course_name,
    si.instructor_name
FROM Student_Instructor si
INNER JOIN Instructor_Course ic
ON si.instructor_name = ic.instructor_name;