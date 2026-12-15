package sio.gestionbibliotheque.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import sio.gestionbibliotheque.dto.EmpruntEtudiantLivre;
import sio.gestionbibliotheque.entities.DetailEmprunt;
import sio.gestionbibliotheque.entities.DetailEmpruntId;

import java.util.List;

@Repository
public interface DetailEmpruntRepository extends JpaRepository<DetailEmprunt, DetailEmpruntId>
{
    @Query("select new sio.gestionbibliotheque.dto.EmpruntEtudiantLivre(e.id,e.dateEmprunt,et.nom,l.titre) from DetailEmprunt d join Emprunt e on d.unEmprunt = e.id join Etudiant et on e.unEtudiant.id = et.id order by e.id")
    List<EmpruntEtudiantLivre> findAllEmpruntsAvecEtudiantEtLivre();
}

// public interface DetailEmpruntRepository extends