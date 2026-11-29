
package ma.atelier.model;

import jakarta.persistence.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "etudiant")
public class Etudiant extends Personne {

    @Column(unique = true, nullable = false)
    private String matricule;

    @OneToMany(mappedBy = "etudiant",
            cascade = CascadeType.ALL,
            orphanRemoval = true)
    private List<Inscription> inscriptions = new ArrayList<>();

    protected Etudiant() {
    }

    public Etudiant(String nom, String prenom,
                    String email, String matricule) {
        super(nom, prenom, email);
        this.matricule = matricule;
    }

    public void inscrire(Cours cours, LocalDate date, Double note) {

        Inscription inscription =
                new Inscription(this, cours, date, note);

        inscriptions.add(inscription);

        cours.getInscriptions().add(inscription);
    }

    public String getMatricule() {
        return matricule;
    }

    public List<Inscription> getInscriptions() {
        return inscriptions;
    }
}
