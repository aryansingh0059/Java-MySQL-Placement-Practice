-- Exercise 28: Many to many join
USE placement_sql_practice;

SELECT e.name,p.name AS project,ep.hours FROM employee_projects ep JOIN employees e ON e.employee_id=ep.employee_id JOIN projects p ON p.project_id=ep.project_id;
