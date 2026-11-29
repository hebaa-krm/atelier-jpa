
package ma.atelier.model;

import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "cours")
public class Cours {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String intitule;

    private int credits;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "enseignant_id")
    private Enseignant enseignant;

    @OneToMany(mappedBy = "cours",
            cascade = CascadeType.ALL,
            orphanRemoval = true)
    private List<Inscription> inscriptions = new ArrayList<>();

    protected Cours() {
    }

    public Cours(String intitule, int credits,
                 Enseignant enseignant) {

        this.intitule = intitule;
        this.credits = credits;
        this.enseignant = enseignant;

        if (enseignant != null) {
            enseignant.getCours().add(this);
        }
    }

    public Long getId() {
        return id;
    }

    public String getIntitule() {
        return intitule;
    }

    public int getCredits() {
        return credits;
    }

    public Enseignant getEnseignant() {
        return enseignant;
    }

    public List<Inscription> getInscriptions() {
        return inscriptions;
    }
}
