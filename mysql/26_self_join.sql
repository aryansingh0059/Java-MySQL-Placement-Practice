-- Exercise 26: Self join
USE placement_sql_practice;

SELECT e.name,m.name AS manager FROM employees e LEFT JOIN employees m ON e.manager_id=m.employee_id;
