package atlix.model.repository;

import atlix.model.db.Product;
import atlix.util.JPAUtil;
import jakarta.persistence.EntityManager;
import jakarta.transaction.Transactional;

public class ProductRepository {

    private final EntityManager entityManager;

    public ProductRepository(){
        entityManager = JPAUtil.getEntityManager();
    }

    @Transactional
    public void save(Product product){
        entityManager.getTransaction().begin();
        entityManager.persist(product);
        entityManager.getTransaction().commit();
    }
}
