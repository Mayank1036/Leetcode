# Write your MySQL query statement below
select (
    select DISTINCT salary 
    from Employee
    ORDER by salary DESC
    LIMIT 1 OFFSET 1
) as SecondHighestSalary;