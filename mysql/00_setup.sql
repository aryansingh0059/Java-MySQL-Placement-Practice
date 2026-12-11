-- MySQL 8.0+ | Run only in a disposable practice database.
CREATE DATABASE IF NOT EXISTS placement_sql_practice;
USE placement_sql_practice;
DROP VIEW IF EXISTS employee_directory;
DROP PROCEDURE IF EXISTS employees_by_department;
DROP TABLE IF EXISTS employee_projects, salaries, employees, projects, departments;
CREATE TABLE departments (department_id INT PRIMARY KEY, name VARCHAR(50) NOT NULL UNIQUE);
CREATE TABLE employees (employee_id INT PRIMARY KEY, name VARCHAR(60) NOT NULL, department_id INT, manager_id INT, salary DECIMAL(10,2) NOT NULL CHECK(salary>=0), hire_date DATE NOT NULL, FOREIGN KEY(department_id) REFERENCES departments(department_id), FOREIGN KEY(manager_id) REFERENCES employees(employee_id));
CREATE TABLE projects (project_id INT PRIMARY KEY, name VARCHAR(80) NOT NULL, budget DECIMAL(12,2) NOT NULL);
CREATE TABLE employee_projects (employee_id INT, project_id INT, hours INT NOT NULL CHECK(hours>=0), PRIMARY KEY(employee_id,project_id), FOREIGN KEY(employee_id) REFERENCES employees(employee_id), FOREIGN KEY(project_id) REFERENCES projects(project_id));
CREATE TABLE salaries (employee_id INT, paid_on DATE, amount DECIMAL(10,2) NOT NULL, PRIMARY KEY(employee_id,paid_on), FOREIGN KEY(employee_id) REFERENCES employees(employee_id));
INSERT INTO departments VALUES (1,'Engineering'),(2,'QA'),(3,'Support'),(4,'Finance');
INSERT INTO employees VALUES (1,'Asha',1,NULL,90000,'2021-03-01'),(2,'Ravi',2,NULL,75000,'2022-04-15'),(3,'Neha',3,NULL,65000,'2022-06-10');
INSERT INTO employees VALUES (4,'Aman',1,1,55000,'2024-01-15'),(5,'Simran',1,1,55000,'2024-02-10'),(6,'Kiran',2,2,45000,'2025-01-01'),(7,'Meera',3,3,40000,'2025-06-20'),(8,'Dev',NULL,NULL,35000,'2026-01-05');
INSERT INTO projects VALUES (1,'Portal',200000),(2,'Automation',150000),(3,'Helpdesk',100000),(4,'Analytics',120000);
INSERT INTO employee_projects VALUES (1,1,30),(4,1,50),(5,1,40),(2,2,30),(6,2,60),(3,3,25),(7,3,45),(4,2,15);
INSERT INTO salaries VALUES (1,'2026-01-31',90000),(1,'2026-02-28',90000),(4,'2026-01-31',55000),(4,'2026-02-28',55000),(6,'2026-01-31',45000),(6,'2026-02-28',45000);
