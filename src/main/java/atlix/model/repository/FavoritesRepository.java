package atlix.model.repository;

import atlix.model.db.Favorites;
import atlix.util.JPAUtil;
import jakarta.persistence.EntityManager;
import jakarta.transaction.Transactional;

public class FavoritesRepository {
    private final EntityManager entityManager;

    public FavoritesRepository(){
        entityManager = JPAUtil.getEntityManager();
    }

    @Transactional
    public void save(Favorites favorites){
        entityManager.getTransaction().begin();
        entityManager.persist(favorites);
        entityManager.getTransaction().commit();
    }
}
