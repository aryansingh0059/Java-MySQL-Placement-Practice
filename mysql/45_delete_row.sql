-- Exercise 45: Delete row
USE placement_sql_practice;

START TRANSACTION;
DELETE FROM employees WHERE employee_id=8;
SELECT * FROM employees WHERE employee_id=8;
ROLLBACK;
