-- Exercise 29: Departments without employees
USE placement_sql_practice;

SELECT d.name FROM departments d LEFT JOIN employees e ON e.department_id=d.department_id WHERE e.employee_id IS NULL;
