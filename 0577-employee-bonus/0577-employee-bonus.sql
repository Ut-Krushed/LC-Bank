# Write your MySQL query statement below
Select Employee.name,Bonus.bonus
From Employee
Left Join Bonus
On Employee.empId=Bonus.empId
WHERE Bonus.bonus is Null
OR Bonus.bonus<1000;