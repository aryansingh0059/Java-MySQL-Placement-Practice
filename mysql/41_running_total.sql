-- Exercise 41: Running total
USE placement_sql_practice;

SELECT employee_id,paid_on,amount,SUM(amount) OVER(PARTITION BY employee_id ORDER BY paid_on ROWS UNBOUNDED PRECEDING) AS running_total FROM salaries;
