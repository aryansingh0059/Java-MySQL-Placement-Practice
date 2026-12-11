-- Exercise 44: Update row
USE placement_sql_practice;

START TRANSACTION;
UPDATE employees SET salary=salary*1.10 WHERE employee_id=4;
SELECT * FROM employees WHERE employee_id=4;
ROLLBACK;
