# MySQL — 50 exercises

Requires MySQL 8.0.16+ (enforced CHECK constraints). Run `00_setup.sql` first in a disposable practice server/database; rerunning setup replaces its sample tables. Then run any numbered exercise independently. Write operations use rollback or clean up practice objects. DDL can implicitly commit; do not run inside an unrelated transaction.

```bash
mysql -u root -p < 00_setup.sql
mysql -u root -p < 01_select_all_employees.sql
```

## Exercise index

1. Select all employees
2. Select specific columns
3. Filter by salary
4. AND and OR
5. BETWEEN
6. IN operator
7. LIKE pattern
8. NULL values
9. DISTINCT
10. ORDER BY
11. LIMIT
12. Column aliases
13. CASE expression
14. String functions
15. Date functions
16. COALESCE
17. Count rows
18. Sum salaries
19. Average salary
20. Minimum and maximum
21. GROUP BY
22. HAVING
23. Inner join
24. Left join
25. Right join
26. Self join
27. Cross join
28. Many to many join
29. Departments without employees
30. Project workload
31. Scalar subquery
32. Second highest salary
33. Correlated subquery
34. EXISTS
35. NOT EXISTS
36. UNION
37. Common table expression
38. ROW_NUMBER
39. DENSE_RANK
40. Department ranking
41. Running total
42. LAG comparison
43. Insert row
44. Update row
45. Delete row
46. Create table with constraints
47. Create view
48. Index and EXPLAIN
49. Stored procedure
50. Transaction and savepoint
