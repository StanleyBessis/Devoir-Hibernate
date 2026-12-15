package sio.gestionbibliotheque.services;

import org.springframework.stereotype.Service;
import sio.gestionbibliotheque.repositories.AuteurRepository;

import java.util.List;

@Service
public class AuteurService
{
    private AuteurRepository auteurRepository;

    public AuteurService(AuteurRepository auteurRepository)
    {
        this.auteurRepository = auteurRepository;
    }

    public List<String> getAllNomsAteurs()
    {
        return auteurRepository.findAllNoms();
    }
}
