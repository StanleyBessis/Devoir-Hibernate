package sio.gestionbibliotheque.services;

import org.springframework.stereotype.Service;
import sio.gestionbibliotheque.repositories.CategorieRepository;

import java.util.List;

@Service
public class CategorieService
{
    private CategorieRepository categorieRepository;

    public CategorieService(CategorieRepository categorieRepository)
    {
        this.categorieRepository = categorieRepository;
    }

    public List<String> getAllLibellesCategories()
    {
        return categorieRepository.findAllLibelles();
    }
}
