-- Exercise 50: Transaction and savepoint
USE placement_sql_practice;

START TRANSACTION;
UPDATE employees SET salary=salary+1000 WHERE employee_id=4;
SAVEPOINT after_first_update;
UPDATE employees SET salary=salary+1000 WHERE employee_id=5;
ROLLBACK TO SAVEPOINT after_first_update;
SELECT employee_id,salary FROM employees WHERE employee_id IN (4,5);
ROLLBACK;
