package sio.gestionbibliotheque.dto;

import java.time.LocalDate;

public class EmpruntEtudiantLivre
{
    private int idEmprunt;
    private LocalDate dateEmprunt;
    private String nomEtudiant;
    private String nomLivre;

    public EmpruntEtudiantLivre(int idEmprunt, LocalDate dateEmprunt, String nomEtudiant, String nomLivre) {
        this.idEmprunt = idEmprunt;
        this.dateEmprunt = dateEmprunt;
        this.nomEtudiant = nomEtudiant;
        this.nomLivre = nomLivre;
    }

    public int getIdEmprunt() {
        return idEmprunt;
    }

    public LocalDate getDateEmprunt() {
        return dateEmprunt;
    }

    public String getNomEtudiant() {
        return nomEtudiant;
    }

    public String getNomLivre() {
        return nomLivre;
    }
}

