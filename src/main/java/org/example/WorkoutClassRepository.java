package org.example;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;

import java.util.List;
import java.util.function.Consumer;
import java.util.function.Function;

public class WorkoutClassRepository {

    private EntityManagerFactory emf;

    public WorkoutClassRepository(EntityManagerFactory emf) {
        this.emf = emf;
    }

    public WorkoutClass findById(int id) {
        try (var em = emf.createEntityManager()) {
            return em.find(WorkoutClass.class, id);
        }
    }

    public List<WorkoutClass> findAll() {
        try (var em = emf.createEntityManager()) {
            return em.createQuery("select w from WorkoutClass w", WorkoutClass.class).getResultList();
        }
    }

    public WorkoutClass create(WorkoutClass workoutClass) {
        try (var em = emf.createEntityManager()) {
            var tx = em.getTransaction();
            tx.begin();
            try {
                em.persist(workoutClass);
            } catch (Exception e) {
                if (!tx.isActive())
                    tx.rollback();
                throw e;
            }
            tx.commit();
            return findById(workoutClass.getId());
        }
    }

    public WorkoutClass update(WorkoutClass workoutClass) {
        return inTransaction(em -> em.merge(workoutClass));
    }

    public void delete(int id) {
        inTransactionVoid(em -> {
            var workoutClass = em.find(WorkoutClass.class, id);
            if (workoutClass != null)
                em.remove(workoutClass);
        });
    }

    public List<WorkoutClass> findByWeekday(String weekday) {
        try (var em = emf.createEntityManager()) {
            var query = em.createQuery("select w from WorkoutClass w where w.weekday = :weekday", WorkoutClass.class);
            query.setParameter("weekday", weekday);
            return query.getResultList();
        }
    }

    private <T> T inTransaction(Function<EntityManager, T> work) {
        try (var em = emf.createEntityManager()) {
            var tx = em.getTransaction();
            try {
                tx.begin();

                T result = work.apply(em);

                tx.commit();
                return result;
            } catch (Exception e) {
                if (!tx.isActive())
                    tx.rollback();
                throw e;
            }
        }
    }

    private void inTransactionVoid(Consumer<EntityManager> work) {
        try (EntityManager em = emf.createEntityManager()) {
            var tx = em.getTransaction();
            try {
                tx.begin();

                work.accept(em);

                tx.commit();
            } catch (Exception e) {
                if (!tx.isActive())
                    tx.rollback();
                throw e;
            }
        }
    }
}
