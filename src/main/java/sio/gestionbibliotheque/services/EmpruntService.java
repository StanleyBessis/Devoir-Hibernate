package sio.gestionbibliotheque.services;

import org.springframework.stereotype.Service;
import sio.gestionbibliotheque.dto.EtudiantNbEmprunts;
import sio.gestionbibliotheque.entities.Emprunt;
import sio.gestionbibliotheque.repositories.EmpruntRepository;
import sio.gestionbibliotheque.repositories.EtudiantRepository;

import java.time.LocalDate;
import java.util.List;

@Service
public class EmpruntService
{
    private EmpruntRepository empruntRepository;
    private EtudiantRepository etudiantRepository;

    public EmpruntService(EmpruntRepository empruntRepository, EtudiantRepository etudiantRepository)
    {
        this.empruntRepository = empruntRepository;
        this.etudiantRepository = etudiantRepository;
    }

    public Emprunt insererEmprunt(String nomEtudiant)
    {
        Emprunt emprunt = new Emprunt();
        emprunt.setDateEmprunt(LocalDate.now());
        emprunt.setUnEtudiant(etudiantRepository.findByNom(nomEtudiant));
        empruntRepository.save(emprunt);
        return emprunt;
    }

    public List<EtudiantNbEmprunts> getNbEmpruntsParEtudiant()
    {
        return empruntRepository.findNbEmpruntsParEtudiant();
    }
}
