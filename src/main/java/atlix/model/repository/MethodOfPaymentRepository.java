package atlix.model.repository;

import atlix.model.db.MethodOfPayment;
import atlix.util.JPAUtil;
import jakarta.persistence.EntityManager;
import jakarta.transaction.Transactional;

public class MethodOfPaymentRepository {
    private final EntityManager entityManager;

    public MethodOfPaymentRepository() {
        entityManager = JPAUtil.getEntityManager();
    }

    @Transactional
    public void save(MethodOfPayment methodOfPayment) {
        entityManager.getTransaction().begin();
        entityManager.persist(methodOfPayment);
        entityManager.getTransaction().commit();
    }
}
