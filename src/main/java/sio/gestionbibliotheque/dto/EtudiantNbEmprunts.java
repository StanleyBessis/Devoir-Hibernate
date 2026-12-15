package sio.gestionbibliotheque.dto;

public class EtudiantNbEmprunts
{
    private String nomEtudiant;
    private Long nbEmprunts;

    public EtudiantNbEmprunts(String nomEtudiant, Long nbEmprunts) {
        this.nomEtudiant = nomEtudiant;
        this.nbEmprunts = nbEmprunts;
    }

    public String getNomEtudiant() {
        return nomEtudiant;
    }

    public Long getNbEmprunts() {
        return nbEmprunts;
    }
}
