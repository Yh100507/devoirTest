package sio.devoir2magazine.controllers.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import sio.devoir2magazine.controllers.entities.Pigiste;

import java.util.List;

@Repository
public interface PigisteRepository extends JpaRepository<Pigiste, Integer>, JpaSpecificationExecutor<Pigiste> {
//2)	La liste des pigistes (uniquement le nom) possédant la spécialité du magazine
    @Query("select p.nomPigiste FROM Pigiste p JOIN Posseder pos on p.idPigiste = pos.numPig JOIN Specialite s on pos.numSpe = s.idSpe where s.nomSpe = :specialite")
    List<String> findNamesBySpecialite(@Param("specialite") String specialite);
    //trouver le numéro d'un pigiste à partir de son nom (dans PigisteRepository).
    @Query("select p.idPigiste FROM Pigiste p where p.nomPigiste = :nomPigiste")
    Integer getIdPigisteByNom(@Param("nomPigiste") String nomPigiste);

}
