-- Exercise 19: Average salary
USE placement_sql_practice;

SELECT ROUND(AVG(salary),2) AS average_salary FROM employees;
