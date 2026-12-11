-- Exercise 31: Scalar subquery
USE placement_sql_practice;

SELECT name,salary FROM employees WHERE salary>(SELECT AVG(salary) FROM employees);
