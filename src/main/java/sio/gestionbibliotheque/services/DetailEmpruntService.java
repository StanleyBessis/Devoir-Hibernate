package sio.gestionbibliotheque.services;

import org.springframework.stereotype.Service;
import sio.gestionbibliotheque.dto.EmpruntEtudiantLivre;
import sio.gestionbibliotheque.entities.DetailEmprunt;
import sio.gestionbibliotheque.entities.DetailEmpruntId;
import sio.gestionbibliotheque.repositories.DetailEmpruntRepository;
import sio.gestionbibliotheque.repositories.EmpruntRepository;
import sio.gestionbibliotheque.repositories.LivreRepository;

import java.util.List;

@Service
public class DetailEmpruntService
{
    private DetailEmpruntRepository detailEmpruntRepository;
    private EmpruntRepository empruntRepository;
    private LivreRepository livreRepository;

    public DetailEmpruntService(DetailEmpruntRepository detailEmpruntRepository, EmpruntRepository empruntRepository, LivreRepository livreRepository)
    {
        this.detailEmpruntRepository = detailEmpruntRepository;
        this.empruntRepository = empruntRepository;
        this.livreRepository = livreRepository;
    }

    public List<EmpruntEtudiantLivre> getAllEmprunts()
    {
        return detailEmpruntRepository.findAllEmpruntsAvecEtudiantEtLivre();

    }

    public void insererDetailEmprunt(int idEmprunt, int idLivre)
    {
        DetailEmpruntId detailEmpruntId = new DetailEmpruntId();
        detailEmpruntId.setNumEmprunt(idEmprunt);
        detailEmpruntId.setNumLivre(idLivre);

        DetailEmprunt detailEmprunt = new DetailEmprunt();
        detailEmprunt.setId(detailEmpruntId);
        detailEmprunt.setUnEmprunt(empruntRepository.findById(idEmprunt).get());
        detailEmprunt.setUnLivre(livreRepository.findById(idLivre).get());
        detailEmpruntRepository.save(detailEmprunt);
    }
}
