package sio.gestionbibliotheque.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import sio.gestionbibliotheque.entities.Auteur;

import java.util.List;

@Repository
public interface AuteurRepository extends JpaRepository<Auteur, Integer>
{
    @Query("select a.nom from Auteur a order by a.id")
    List<String> findAllNoms();

    Auteur findByNom(String nom);
}
