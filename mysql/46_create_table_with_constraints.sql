-- Exercise 46: Create table with constraints
USE placement_sql_practice;

DROP TEMPORARY TABLE IF EXISTS practice_tickets;
CREATE TEMPORARY TABLE practice_tickets (id INT PRIMARY KEY, title VARCHAR(100) NOT NULL, priority INT CHECK(priority BETWEEN 1 AND 5));
INSERT INTO practice_tickets VALUES (1,'Login issue',3);
SELECT * FROM practice_tickets;
DROP TEMPORARY TABLE practice_tickets;
