package korebit.repository;

import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;
import jakarta.transaction.Transactional;
import korebit.dto.Response;
import korebit.model.User;
import korebit.util.JPAUtil;

import java.util.List;
import java.util.Optional;

public class UserRepository implements Repository {

    private final EntityManager entityManager;

    public UserRepository() {
        this.entityManager = JPAUtil.getEntityManager();
    }

    @Override
    public Optional<User> findById(int id) {
        return Optional.ofNullable(
                entityManager.find(User.class, id)
        );
    }

    @Transactional
    @Override
    public Response save(Object user) {
        User placeBean = (User) user;

        entityManager.getTransaction().begin();
        entityManager.persist(placeBean);
        entityManager.getTransaction().commit();

        return new Response(200, true, "User has been saved successfully");
    }

    @Transactional
    @Override
    public Response update(Object entity) {
        User placeBean = (User) entity;

        entityManager.getTransaction().begin();
        entityManager.merge(placeBean);
        entityManager.getTransaction().commit();

        return new Response(200, true, "User has been updated successfully");
    }

    @Transactional
    @Override
    public Response delete(Object entity) {
        User placeBean = (User) entity;

        entityManager.getTransaction().begin();
        entityManager.remove(entityManager.contains(placeBean) ? placeBean : entityManager.merge(placeBean));
        entityManager.getTransaction().commit();

        return new Response(200, true, "User has been deleted successfully");
    }

    @Override
    public List<User> getAll() {
        TypedQuery<User> query = entityManager.createQuery("SELECT c FROM consumers c", User.class);
        return query.getResultList();
    }

    public void close() {
        entityManager.close();
    }
}
