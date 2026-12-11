-- Exercise 04: AND and OR
USE placement_sql_practice;

SELECT * FROM employees WHERE (department_id=1 OR department_id=2) AND salary>=50000;
