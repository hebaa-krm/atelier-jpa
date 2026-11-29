
package ma.atelier.model;

import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "enseignant")
public class Enseignant extends Personne {

    private String specialite;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "departement_id")
    private Departement departement;

    @OneToMany(mappedBy = "enseignant")
    private List<Cours> cours = new ArrayList<>();

    protected Enseignant() {
    }

    public Enseignant(String nom, String prenom,
                      String email, String specialite) {
        super(nom, prenom, email);
        this.specialite = specialite;
    }

    public String getSpecialite() {
        return specialite;
    }

    public Departement getDepartement() {
        return departement;
    }

    public void setDepartement(Departement departement) {
        this.departement = departement;
    }

    public List<Cours> getCours() {
        return cours;
    }
}
