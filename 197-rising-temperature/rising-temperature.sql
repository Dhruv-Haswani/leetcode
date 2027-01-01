with weather1 as(
    select id,recordDate,temperature,
    lag(temperature) over(order by recordDate) as prev_temp,
    lag(recordDate) over(order by recordDate) as prev_date
    from Weather
) 
select id from weather1 where temperature > prev_temp and datediff(recordDate,prev_date)=1;