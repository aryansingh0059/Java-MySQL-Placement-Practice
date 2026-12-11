-- Exercise 43: Insert row
USE placement_sql_practice;

START TRANSACTION;
INSERT INTO employees VALUES (99,'Demo',1,1,42000,'2026-12-01');
SELECT * FROM employees WHERE employee_id=99;
ROLLBACK;
