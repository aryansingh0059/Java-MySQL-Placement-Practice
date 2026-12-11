-- Exercise 33: Correlated subquery
USE placement_sql_practice;

SELECT e.name,e.salary FROM employees e WHERE e.salary>(SELECT AVG(x.salary) FROM employees x WHERE x.department_id=e.department_id);
