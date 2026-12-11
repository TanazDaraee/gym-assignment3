# Assignment 3

## 3

### Pass en viss veckodag, sorterade på starttid
```
select *
from workout_class
where weekday = 'Fredag'
order by start_time asc;
```

### Pass med instruktörens namn (JOIN)
```
SELECT workout_class.workout_name,
       workout_class.weekday,
       workout_class.start_time,
       instructor.instructor_name
FROM workout_class
         JOIN instructor
              ON workout_class.instructor_id = instructor.instructor_id;
```
### Antal pass per instruktör (GROUP BY)
```
select
    instructor_name,
    count(workout_class.workout_id) AS antal_pass
from instructor
left join workout_class
on instructor.instructor_id = workout_class.instructor_id
group by instructor.instructor_id, instructor_name;
```
### Instruktör utan pass (LEFT JOIN eller subfråga)
```
select
    instructor.instructor_id,
    instructor.instructor_name,
    instructor.instructor_phonenumber
from instructor
left join workout_class
    on instructor.instructor_id = workout_class.instructor_id
where workout_class.workout_id is null;
```