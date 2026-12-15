package sio.gestionbibliotheque.services;

import org.springframework.stereotype.Service;
import sio.gestionbibliotheque.repositories.EtudiantRepository;

import java.util.List;

@Service
public class EtudiantService
{
    private EtudiantRepository etudiantRepository;

    public EtudiantService(EtudiantRepository etudiantRepository)
    {
        this.etudiantRepository = etudiantRepository;
    }

    public List<String> getAllNomsEtudiants()
    {
        return etudiantRepository.findAllNoms();
    }
}
