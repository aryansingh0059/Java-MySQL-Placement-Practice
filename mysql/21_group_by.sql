-- Exercise 21: GROUP BY
USE placement_sql_practice;

SELECT department_id,COUNT(*) AS headcount FROM employees GROUP BY department_id;
