-- Exercise 32: Second highest salary
USE placement_sql_practice;

SELECT MAX(salary) AS second_highest FROM employees WHERE salary<(SELECT MAX(salary) FROM employees);
