package sio.gestionbibliotheque.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import sio.gestionbibliotheque.dto.EtudiantNbEmprunts;
import sio.gestionbibliotheque.entities.Emprunt;

import java.util.List;

@Repository
public interface EmpruntRepository extends JpaRepository<Emprunt, Integer>
{
    @Query("select new sio.gestionbibliotheque.dto.EtudiantNbEmprunts(e.nom, count(*)) from Etudiant e left join Emprunt em on em.unEtudiant = e.id group by e.id, e.nom order by e.id")
    List<EtudiantNbEmprunts> findNbEmpruntsParEtudiant();
}
