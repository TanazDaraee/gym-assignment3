package org.example;

import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityManager;
import jakarta.persistence.Persistence;
import jakarta.persistence.TypedQuery;

public class Main {

    static void main() {

        try (EntityManagerFactory emf = Persistence.createEntityManagerFactory("jpa-hibernate-mysql")) {
            var workoutClassRepository = new WorkoutClassRepository(emf);

            findAll(workoutClassRepository);
            findById(workoutClassRepository);
            delete(workoutClassRepository);
            update(workoutClassRepository);
            findByWeekday(workoutClassRepository);
        }
    }

    private static void findAll(WorkoutClassRepository workoutClassRepository) {
        IO.println("-------------- findAll() --------------");
        IO.println(workoutClassRepository.findAll());
    }

    private static void findById(WorkoutClassRepository workoutClassRepository) {
        IO.println("-------------- findById(2) --------------");
        IO.println(workoutClassRepository.findById(2));
    }

    private static void delete(WorkoutClassRepository workoutClassRepository) {
        IO.println("-------------- delete(1) --------------");
        workoutClassRepository.delete(1);
        IO.println(workoutClassRepository.findAll());
    }

    private static void update(WorkoutClassRepository workoutClassRepository) {
        IO.println("-------------- update(3) --------------");
        var workoutClass = workoutClassRepository.findById(3);
        workoutClass.setWeekday("Fredag");
        IO.println(workoutClassRepository.update(workoutClass));
    }

    private static void findByWeekday(WorkoutClassRepository workoutClassRepository) {
        IO.println("-------------- findByWeekday(Fredag) --------------");
        IO.println(workoutClassRepository.findByWeekday("Fredag"));
    }
}
