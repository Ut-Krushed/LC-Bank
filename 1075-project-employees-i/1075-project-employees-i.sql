# Write your MySQL query statement below
Select p.project_id , Round(Sum(e.experience_years)/Count(p.project_id),2) as average_years
From Project p
Left Join Employee e
ON p.employee_id=e.employee_id
Group By p.project_id 