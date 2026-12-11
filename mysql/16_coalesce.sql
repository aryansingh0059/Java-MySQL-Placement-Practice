-- Exercise 16: COALESCE
USE placement_sql_practice;

SELECT name, COALESCE(department_id,0) AS department_or_zero FROM employees;
