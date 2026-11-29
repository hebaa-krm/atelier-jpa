
package ma.atelier.model;

import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "departement")
@NamedQuery(
        name = "Departement.avecEnseignants",
        query = "SELECT DISTINCT d FROM Departement d " +
                "LEFT JOIN FETCH d.enseignants " +
                "WHERE d.nom = :nom"
)
public class Departement {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String nom;

    @OneToMany(mappedBy = "departement",
            cascade = CascadeType.PERSIST)
    private List<Enseignant> enseignants = new ArrayList<>();

    public Departement() {
    }

    public Departement(String nom) {
        this.nom = nom;
    }

    public void ajouterEnseignant(Enseignant e) {
        enseignants.add(e);
        e.setDepartement(this);
    }

    public Long getId() {
        return id;
    }

    public String getNom() {
        return nom;
    }

    public List<Enseignant> getEnseignants() {
        return enseignants;
    }
}
