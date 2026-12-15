package sio.gestionbibliotheque.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import sio.gestionbibliotheque.entities.Categorie;

import java.util.List;

@Repository
public interface CategorieRepository extends JpaRepository<Categorie, Integer>
{
    @Query("select c.libelle from Categorie c order by c.id")
    List<String> findAllLibelles();

    Categorie findByLibelle(String libelle);
}
