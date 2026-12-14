package sio.devoir2magazine.controllers.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import sio.devoir2magazine.controllers.entities.Magazine;
import sio.devoir2magazine.controllers.entities.Pigiste;

import java.util.List;

@Repository
public interface PigisteRepository extends JpaRepository<Pigiste, Integer>, JpaSpecificationExecutor<Pigiste> {
    // on veux la liste des pongiste uniquement le nom du pigiste qui ont la mme specialite que le magazine selectionner
    @Query("SELECT p.nomPigiste FROM Pigiste p JOIN Posseder pos ON p.idPigiste = pos.numPig JOIN Specialite s ON pos.numSpe = s.idSpe JOIN Magazine m ON s.idSpe = m.numSpecialite WHERE m.idMag = :idMagazine")
    List<String> getPigistesByMagazineId(@Param("idMagazine") Integer idMagazine);

    @Query("SELECT p.idPigiste FROM Pigiste p WHERE p.nomPigiste = :nom")
    Integer getIdPigisteByNom(@Param("nom") String nom);


}