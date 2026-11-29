
package ma.atelier;

import ma.atelier.model.*;
import ma.atelier.service.*;

import java.util.List;

public class Main {

    public static void main(String[] args) {

        ScolariteService service = new ScolariteService();
        RequetesService requetes = new RequetesService();

        try {

            // 1. Créer département et enseignant
            Long idEnseignant =
                    service.creerDepartementEtEnseignant();

            System.out.println("Enseignant créé : " + idEnseignant);


            // 2. Inscrire les étudiants
            service.inscrireEtudiant();


            // 3. Afficher les étudiants du cours Spring Boot
            System.out.println("\n--- Etudiants Spring Boot ---");

            List<Etudiant> etudiants =
                    requetes.etudiantsDuCours("Spring Boot");

            for (Etudiant e : etudiants) {
                System.out.println(
                        e.getNom() + " " + e.getPrenom()
                );
            }


            // 4. Afficher les moyennes
            System.out.println("\n--- Moyennes par cours ---");

            List<Object[]> moyennes =
                    requetes.moyennesParCours(10.0);

            for (Object[] ligne : moyennes) {

                System.out.println(
                        ligne[0] + " -> " + ligne[1]
                );
            }


            // 5. Afficher le département et ses enseignants
            System.out.println("\n--- Departement ---");

            Departement d =
                    requetes.departementAvecEnseignants(
                            "Informatique"
                    );

            System.out.println("Departement : " + d.getNom());

            for (Enseignant e : d.getEnseignants()) {

                System.out.println(
                        e.getNom() + " " + e.getPrenom()
                );
            }


            // 6. Afficher toutes les personnes
            System.out.println("\n--- Toutes les personnes ---");

            List<Personne> personnes =
                    requetes.toutesLesPersonnes();

            for (Personne p : personnes) {

                System.out.println(
                        p.getClass().getSimpleName()
                                + " : " + p.getNom()
                );
            }

        } finally {

            // 7. Fermer la fabrique
            JpaUtil.fermer();
        }
    }}