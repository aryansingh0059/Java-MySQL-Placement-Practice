-- Exercise 30: Project workload
USE placement_sql_practice;

SELECT p.name,COALESCE(SUM(ep.hours),0) AS total_hours FROM projects p LEFT JOIN employee_projects ep ON p.project_id=ep.project_id GROUP BY p.project_id,p.name;
