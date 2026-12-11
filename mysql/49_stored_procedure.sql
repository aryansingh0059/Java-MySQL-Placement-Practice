-- Exercise 49: Stored procedure
USE placement_sql_practice;

DROP PROCEDURE IF EXISTS employees_by_department;
CREATE PROCEDURE employees_by_department(IN dept INT) SELECT name,salary FROM employees WHERE department_id=dept;
CALL employees_by_department(1);
DROP PROCEDURE employees_by_department;
