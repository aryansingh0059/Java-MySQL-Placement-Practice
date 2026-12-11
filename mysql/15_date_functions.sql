-- Exercise 15: Date functions
USE placement_sql_practice;

SELECT name, hire_date, TIMESTAMPDIFF(YEAR,hire_date,'2026-12-01') AS years_served FROM employees;
