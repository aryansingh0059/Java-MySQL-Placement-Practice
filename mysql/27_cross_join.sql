-- Exercise 27: Cross join
USE placement_sql_practice;

SELECT d.name AS department,p.name AS project FROM departments d CROSS JOIN projects p;
