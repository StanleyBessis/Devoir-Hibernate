package sio.gestionbibliotheque.entities;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;

import java.io.Serial;
import java.io.Serializable;
import java.util.Objects;

@Embeddable
public class DetailEmpruntId implements Serializable {
    @Serial
    private static final long serialVersionUID = -5634594441304725699L;
    @Column(name = "numEmprunt", nullable = false)
    private Integer numEmprunt;

    @Column(name = "numLivre", nullable = false)
    private Integer numLivre;

    public Integer getNumEmprunt() {
        return numEmprunt;
    }

    public void setNumEmprunt(Integer numEmprunt) {
        this.numEmprunt = numEmprunt;
    }

    public Integer getNumLivre() {
        return numLivre;
    }

    public void setNumLivre(Integer numLivre) {
        this.numLivre = numLivre;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        DetailEmpruntId entity = (DetailEmpruntId) o;
        return Objects.equals(this.numEmprunt, entity.numEmprunt) &&
                Objects.equals(this.numLivre, entity.numLivre);
    }

    @Override
    public int hashCode() {
        return Objects.hash(numEmprunt, numLivre);
    }

    /*

     */
}