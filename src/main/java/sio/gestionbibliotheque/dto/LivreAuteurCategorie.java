package sio.gestionbibliotheque.dto;

public class LivreAuteurCategorie
{
    private int idLivre;
    private String titre;
    private int annee;
    private String nomAuteur;
    private String nomCategorie;

    public LivreAuteurCategorie(int idLivre, String titre, int annee, String nomAuteur, String nomCategorie) {
        this.idLivre = idLivre;
        this.titre = titre;
        this.annee = annee;
        this.nomAuteur = nomAuteur;
        this.nomCategorie = nomCategorie;
    }

    public int getIdLivre() {
        return idLivre;
    }

    public String getTitre() {
        return titre;
    }

    public int getAnnee() {
        return annee;
    }

    public String getNomAuteur() {
        return nomAuteur;
    }

    public String getNomCategorie() {
        return nomCategorie;
    }
}
