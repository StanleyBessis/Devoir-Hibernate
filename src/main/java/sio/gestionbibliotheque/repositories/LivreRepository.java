package sio.gestionbibliotheque.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import sio.gestionbibliotheque.dto.LivreAuteurCategorie;
import sio.gestionbibliotheque.entities.Livre;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface LivreRepository extends JpaRepository<Livre, Integer>
{
    @Query("select new sio.gestionbibliotheque.dto.LivreAuteurCategorie(l.id,l.titre,l.annee,a.nom,c.libelle) from Livre l join Auteur a on l.unAuteur.id = a.id join Categorie c on l.uneCategorie.id = c.id order by a.id, l.id")
    List<LivreAuteurCategorie> findAllLivresAvecAuteurEtCategorie();

    @Query("select l from Livre l where l.id not in (select d.unLivre.id from DetailEmprunt d where d.unEmprunt.dateRetour is null order by l.id")
    List<Livre> findLivresDisponibles(@Param("dateDuJour") LocalDate dateDuJour);
}
