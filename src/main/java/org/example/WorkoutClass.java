package org.example;

import jakarta.persistence.*;

import java.sql.Time;

@Entity
@Table(name = "workout_class")
public class WorkoutClass {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "workout_id")
    private Integer id;

    @Column(name = "workout_name")
    private String name;

    @Column(name = "start_time")
    private Time time;

    @Column(name = "max_spots")
    private Integer spots;

    private String weekday;

    @ManyToOne
    @JoinColumn(name = "instructor_id")
    private Instructor instructor;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Instructor getInstructor() {
        return instructor;
    }

    public void setInstructor(Instructor instructor) {
        this.instructor = instructor;
    }

    public Integer getSpots() {
        return spots;
    }

    public void setSpots(Integer spots) {
        this.spots = spots;
    }

    public Time getTime() {
        return time;
    }

    public void setTime(Time time) {
        this.time = time;
    }

    public String getWeekday() {
        return weekday;
    }

    public void setWeekday(String weekday) {
        this.weekday = weekday;
    }

    @Override
    public String toString() {
        return "WorkoutClass{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", time=" + time +
                ", spots=" + spots +
                ", weekday='" + weekday + '\'' +
                ", instructor=" + instructor +
                '}';
    }
}