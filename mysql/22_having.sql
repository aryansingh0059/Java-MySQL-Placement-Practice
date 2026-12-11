-- Exercise 22: HAVING
USE placement_sql_practice;

SELECT department_id,AVG(salary) AS average_salary FROM employees GROUP BY department_id HAVING AVG(salary)>50000;
