
package ma.atelier.model;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "inscription")
@NamedQueries({

        @NamedQuery(
                name = "Inscription.etudiantsParCours",
                query = "SELECT i.etudiant FROM Inscription i " +
                        "WHERE i.cours.intitule = :intitule " +
                        "ORDER BY i.etudiant.nom"
        ),

        @NamedQuery(
                name = "Inscription.moyenneParCours",
                query = "SELECT i.cours.intitule, AVG(i.note) " +
                        "FROM Inscription i " +
                        "WHERE i.note IS NOT NULL " +
                        "GROUP BY i.cours.intitule " +
                        "HAVING AVG(i.note) >= :seuil " +
                        "ORDER BY AVG(i.note) DESC"
        ),

        @NamedQuery(
                name = "Inscription.parEnseignant",
                query = "SELECT i FROM Inscription i " +
                        "WHERE i.note IS NOT NULL " +
                        "AND i.cours.enseignant.id = :enseignantId"
        )
})
public class Inscription {

    @EmbeddedId
    private InscriptionId id = new InscriptionId();

    @ManyToOne(fetch = FetchType.LAZY)
    @MapsId("etudiantId")
    @JoinColumn(name = "etudiant_id")
    private Etudiant etudiant;

    @ManyToOne(fetch = FetchType.LAZY)
    @MapsId("coursId")
    @JoinColumn(name = "cours_id")
    private Cours cours;

    @Column(name = "date_inscription")
    private LocalDate dateInscription;

    private Double note;

    protected Inscription() {
    }

    public Inscription(Etudiant etudiant, Cours cours,
                       LocalDate dateInscription, Double note) {

        this.etudiant = etudiant;
        this.cours = cours;
        this.dateInscription = dateInscription;
        this.note = note;
    }

    public Etudiant getEtudiant() {
        return etudiant;
    }

    public Cours getCours() {
        return cours;
    }

    public LocalDate getDateInscription() {
        return dateInscription;
    }

    public Double getNote() {
        return note;
    }
}
