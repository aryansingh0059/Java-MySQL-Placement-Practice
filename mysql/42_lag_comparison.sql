-- Exercise 42: LAG comparison
USE placement_sql_practice;

SELECT employee_id,paid_on,amount,LAG(amount) OVER(PARTITION BY employee_id ORDER BY paid_on) AS previous_amount FROM salaries;
