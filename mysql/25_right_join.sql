-- Exercise 25: Right join
USE placement_sql_practice;

SELECT e.name,d.name AS department FROM employees e RIGHT JOIN departments d ON e.department_id=d.department_id;
