
package ma.atelier.model;

import jakarta.persistence.Embeddable;
import java.io.Serializable;
import java.util.Objects;

@Embeddable
public class InscriptionId implements Serializable {

    private Long etudiantId;
    private Long coursId;

    public InscriptionId() {
    }

    public InscriptionId(Long etudiantId, Long coursId) {
        this.etudiantId = etudiantId;
        this.coursId = coursId;
    }

    @Override
    public boolean equals(Object obj) {

        if (this == obj) {
            return true;
        }

        if (!(obj instanceof InscriptionId)) {
            return false;
        }

        InscriptionId autre = (InscriptionId) obj;

        return Objects.equals(etudiantId, autre.etudiantId)
                && Objects.equals(coursId, autre.coursId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(etudiantId, coursId);
    }
}
