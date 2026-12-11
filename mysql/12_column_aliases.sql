-- Exercise 12: Column aliases
USE placement_sql_practice;

SELECT name AS employee_name,salary*12 AS annual_salary FROM employees;
