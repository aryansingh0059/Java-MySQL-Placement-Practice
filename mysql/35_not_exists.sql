-- Exercise 35: NOT EXISTS
USE placement_sql_practice;

SELECT e.name FROM employees e WHERE NOT EXISTS (SELECT 1 FROM employee_projects ep WHERE ep.employee_id=e.employee_id);
