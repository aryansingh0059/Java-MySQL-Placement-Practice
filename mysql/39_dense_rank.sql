-- Exercise 39: DENSE_RANK
USE placement_sql_practice;

SELECT name,salary,DENSE_RANK() OVER(ORDER BY salary DESC) AS salary_rank FROM employees;
