-- Exercise 11: LIMIT
USE placement_sql_practice;

SELECT name,salary FROM employees ORDER BY salary DESC,employee_id LIMIT 3;
