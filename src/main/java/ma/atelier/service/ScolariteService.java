
package ma.atelier.service;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;

import ma.atelier.model.*;
import java.time.LocalDate;

public class ScolariteService {

    public Long creerDepartementEtEnseignant() {

        EntityManager em = JpaUtil.getEmf().createEntityManager();
        EntityTransaction tx = em.getTransaction();

        try {
            tx.begin();

            Departement d = new Departement("Informatique");

            Enseignant e = new Enseignant(
                    "Alaoui", "Karim",
                    "karim@gmail.com", "Java EE"
            );

            d.ajouterEnseignant(e);

            em.persist(d);
            em.persist(e);

            Cours c1 = new Cours("JPA Hibernate", 4, e);
            Cours c2 = new Cours("SQL avancé", 3, e);

            em.persist(c1);
            em.persist(c2);

            tx.commit();

            return e.getId();

        } catch (Exception ex) {

            if (tx.isActive()) {
                tx.rollback();
            }

            throw ex;

        } finally {
            em.close();
        }
    }

    public void inscrireEtudiant() {

        EntityManager em = JpaUtil.getEmf().createEntityManager();
        EntityTransaction tx = em.getTransaction();

        try {
            tx.begin();

            Etudiant e1 = new Etudiant(
                    "Benani", "Sara",
                    "sara@gmail.com", "E001"
            );

            Etudiant e2 = new Etudiant(
                    "Tazi", "Omar",
                    "omar@gmail.com", "E002"
            );

            Cours cours = new Cours("Spring Boot", 4, null);

            em.persist(e1);
            em.persist(e2);
            em.persist(cours);

            Inscription i1 = new Inscription(
                    e1, cours, LocalDate.now(), 16.5
            );

            Inscription i2 = new Inscription(
                    e2, cours, LocalDate.now(), 12.0
            );

            e1.getInscriptions().add(i1);
            e2.getInscriptions().add(i2);

            cours.getInscriptions().add(i1);
            cours.getInscriptions().add(i2);

            em.persist(i1);
            em.persist(i2);

            tx.commit();

        } catch (Exception ex) {

            if (tx.isActive()) {
                tx.rollback();
            }

            throw ex;

        } finally {
            em.close();
        }
    }
}
