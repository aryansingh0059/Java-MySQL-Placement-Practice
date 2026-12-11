-- Exercise 14: String functions
USE placement_sql_practice;

SELECT name, UPPER(name) AS uppercase_name, CHAR_LENGTH(name) AS name_length FROM employees;
