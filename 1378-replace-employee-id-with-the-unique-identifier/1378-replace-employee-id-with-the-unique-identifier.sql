# Write your MySQL query statement below
Select eu.unique_id AS unique_id, e.name AS name
From Employees e
Left Join EmployeeUni eu
ON e.id=eu.id;