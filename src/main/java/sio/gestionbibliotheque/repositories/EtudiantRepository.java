package sio.gestionbibliotheque.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import sio.gestionbibliotheque.entities.Etudiant;

import java.util.List;

@Repository
public interface EtudiantRepository extends JpaRepository<Etudiant, Integer>
{
    @Query("select e.nom from Etudiant e order by e.id")
    List<String> findAllNoms();

    Etudiant findByNom(String nom);
}
