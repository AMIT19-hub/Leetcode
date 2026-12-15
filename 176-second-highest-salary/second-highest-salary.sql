# Write your MySQL query statement below
select MAX(salary) as SecondHighestSalary
from Employee as emp
where emp.salary<(select MAX(salary) from Employee);