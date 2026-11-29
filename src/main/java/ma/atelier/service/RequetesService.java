
package ma.atelier.service;

import jakarta.persistence.EntityManager;
import ma.atelier.model.*;

import java.util.List;

public class RequetesService {

    public List<Etudiant> etudiantsDuCours(String intitule) {

        try (EntityManager em =
                     JpaUtil.getEmf().createEntityManager()) {

            return em.createNamedQuery(
                            "Inscription.etudiantsParCours",
                            Etudiant.class
                    )
                    .setParameter("intitule", intitule)
                    .getResultList();
        }
    }

    public List<Object[]> moyennesParCours(Double seuil) {

        try (EntityManager em =
                     JpaUtil.getEmf().createEntityManager()) {

            return em.createNamedQuery(
                            "Inscription.moyenneParCours"
                    )
                    .setParameter("seuil", seuil)
                    .getResultList();
        }
    }

    public Departement departementAvecEnseignants(String nom) {

        try (EntityManager em =
                     JpaUtil.getEmf().createEntityManager()) {

            return em.createNamedQuery(
                            "Departement.avecEnseignants",
                            Departement.class
                    )
                    .setParameter("nom", nom)
                    .getSingleResult();
        }
    }

    public List<Personne> toutesLesPersonnes() {

        try (EntityManager em =
                     JpaUtil.getEmf().createEntityManager()) {

            return em.createQuery(
                    "SELECT p FROM Personne p ORDER BY p.nom",
                    Personne.class
            ).getResultList();
        }
    }
}
