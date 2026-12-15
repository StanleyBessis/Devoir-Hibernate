package sio.gestionbibliotheque.services;

import org.springframework.stereotype.Service;
import sio.gestionbibliotheque.dto.LivreAuteurCategorie;
import sio.gestionbibliotheque.entities.Livre;
import sio.gestionbibliotheque.repositories.AuteurRepository;
import sio.gestionbibliotheque.repositories.CategorieRepository;
import sio.gestionbibliotheque.repositories.LivreRepository;

import java.time.LocalDate;
import java.util.List;

@Service
public class LivreService
{
    private LivreRepository livreRepository;
    private AuteurRepository auteurRepository;
    private CategorieRepository categorieRepository;

    public LivreService(LivreRepository livreRepository, AuteurRepository auteurRepository, CategorieRepository categorieRepository)
    {
        this.livreRepository = livreRepository;
        this.auteurRepository = auteurRepository;
        this.categorieRepository = categorieRepository;
    }

    public List<LivreAuteurCategorie> getAllLivres()
    {
        return livreRepository.findAllLivresAvecAuteurEtCategorie();
    }

    public List<Livre> getAllLivresDisponibles()
    {
        return livreRepository.findLivresDisponibles(LocalDate.now());
    }

    public long getNombreLivres()
    {
        return livreRepository.count();
    }

    public void insererLivre(String titre, int annee, String nomAuteur, String libelleCategorie)
    {
        Livre livre = new Livre();
        livre.setTitre(titre);
        livre.setAnnee(annee);
        livre.setUnAuteur(auteurRepository.findByNom(nomAuteur));
        livre.setUneCategorie(categorieRepository.findByLibelle(libelleCategorie));
        livreRepository.save(livre);
    }
}
