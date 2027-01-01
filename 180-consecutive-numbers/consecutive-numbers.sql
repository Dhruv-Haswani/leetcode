# Write your MySQL query statement below
select distinct num as ConsecutiveNums from(
    select num , lead(num,1)  over(order by id) as next_num, lead(num,2) over(order by id) as next_next_num
    from Logs
) t
where num = next_num and next_num = next_next_num;