-- Exercise 13: CASE expression
USE placement_sql_practice;

SELECT name, CASE WHEN salary>=75000 THEN 'High' WHEN salary>=50000 THEN 'Medium' ELSE 'Entry' END AS salary_band FROM employees;
