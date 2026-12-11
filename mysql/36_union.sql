-- Exercise 36: UNION
USE placement_sql_practice;

SELECT name FROM employees WHERE department_id=1 UNION SELECT name FROM employees WHERE salary>=75000;
