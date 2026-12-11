-- Exercise 38: ROW_NUMBER
USE placement_sql_practice;

SELECT name,salary,ROW_NUMBER() OVER(ORDER BY salary DESC,employee_id) AS row_num FROM employees;
