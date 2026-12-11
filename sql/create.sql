drop database if exists gymdb;

create database gymdb;

use gymdb;

create table instructor
(
    instructor_id          INT primary key,
    instructor_name        VARCHAR(255) not null,
    instructor_phonenumber VARCHAR(255) not null
);

create table workout_class
(
    workout_id    INT auto_increment primary key,
    workout_name  VARCHAR(255) not null,
    weekday       VARCHAR(255) not null,
    start_time    TIME         not null,
    max_spots     INT          not null,
    instructor_id INT,
    constraint check_max_spots
        check (max_spots >= 0),
    foreign key (instructor_id) references instructor (instructor_id)
);

insert into instructor (instructor_id, instructor_name, instructor_phonenumber)
values (1, 'Anna Berg', '070-111 11 11'),
       (2, 'Erik Holm', '070-222 22 22');

insert into workout_class (workout_name, weekday, start_time, max_spots, instructor_id)
values ('Yoga', 'Onsdag', '15:00:00', 20, 1),
       ('Zumba', 'Fredag', '12:30:00', 20, 1),
       ('Pilates', 'Lördag', '13:00:00', 15, 1),
       ('Pilates', 'Söndag', '15:45:00', 15, 1);
