package korebit.util;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import java.util.HashMap;
import java.util.Map;

public class JPAUtil {
    private static final EntityManagerFactory emf;

    static {
        Map<String, Object> overrides = new HashMap<>();

        overrides.put("jakarta.persistence.jdbc.url", "jdbc:postgresql://localhost:5432/galdora?currentSchema=galdora");
        overrides.put("jakarta.persistence.jdbc.user", "galdora_root");
        overrides.put("jakarta.persistence.jdbc.password", "root");
        overrides.put("jakarta.persistence.jdbc.driver", "org.postgresql.Driver");
        overrides.put("hibernate.dialect", "org.hibernate.dialect.PostgreSQLDialect");
        overrides.put("hibernate.hbm2ddl.auto", "update");

        emf = Persistence.createEntityManagerFactory("prometheus", overrides);
    }

    public static EntityManager getEntityManager() {
        return emf.createEntityManager();
    }

    public static void shutdown() {
        if (emf != null && emf.isOpen()) {
            emf.close();
        }
    }
}
