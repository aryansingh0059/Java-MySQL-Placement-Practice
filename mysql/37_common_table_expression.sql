-- Exercise 37: Common table expression
USE placement_sql_practice;

WITH dept_pay AS (SELECT department_id,AVG(salary) AS avg_salary FROM employees GROUP BY department_id) SELECT * FROM dept_pay WHERE avg_salary>50000;
