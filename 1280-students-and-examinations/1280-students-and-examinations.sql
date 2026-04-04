# Write your MySQL query statement below
Select  s1.student_id , s1.student_name , s2.subject_name 
, Count(e.subject_name) AS attended_exams
From Students s1
Cross Join Subjects s2
Left Join Examinations e
On s1.student_id=e.student_id AND e.subject_name=s2.subject_name
Group By s1.student_id , s1.student_name , s2.subject_name 
Order BY  s1.student_id , s2.subject_name ;