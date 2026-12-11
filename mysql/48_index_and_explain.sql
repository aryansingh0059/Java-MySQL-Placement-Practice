-- Exercise 48: Index and EXPLAIN
USE placement_sql_practice;

CREATE INDEX idx_practice_salary ON employees(salary);
EXPLAIN SELECT * FROM employees WHERE salary>50000;
DROP INDEX idx_practice_salary ON employees;
