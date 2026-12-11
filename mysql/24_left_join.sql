-- Exercise 24: Left join
USE placement_sql_practice;

SELECT e.name,d.name AS department FROM employees e LEFT JOIN departments d ON e.department_id=d.department_id;
