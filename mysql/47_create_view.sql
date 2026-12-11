-- Exercise 47: Create view
USE placement_sql_practice;

CREATE OR REPLACE VIEW employee_directory AS SELECT e.name,d.name AS department FROM employees e LEFT JOIN departments d ON e.department_id=d.department_id;
SELECT * FROM employee_directory;
DROP VIEW employee_directory;
