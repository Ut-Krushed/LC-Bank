# Write your MySQL query statement below
Select Visits.customer_id , Count(Visits.customer_id) AS count_no_trans 
From Visits
Left Join Transactions
On Visits.visit_id=Transactions.visit_id
Where Transactions.transaction_id is Null
Group BY customer_id;