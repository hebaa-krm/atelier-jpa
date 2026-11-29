
package ma.atelier.service;

import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

public class JpaUtil {

    private static final EntityManagerFactory emf =
            Persistence.createEntityManagerFactory("ecolePU");

    private JpaUtil() {
    }

    public static EntityManagerFactory getEmf() {
        return emf;
    }

    public static void fermer() {
        if (emf.isOpen()) {
            emf.close();
        }
    }
}
