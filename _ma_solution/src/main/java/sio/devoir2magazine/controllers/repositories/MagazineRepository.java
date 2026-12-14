package sio.devoir2magazine.controllers.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import sio.devoir2magazine.controllers.dto.MagazineDTO;
import sio.devoir2magazine.controllers.entities.Magazine;

import java.util.List;

@Repository
public interface MagazineRepository extends JpaRepository<MagazineDTO, Integer>, JpaSpecificationExecutor<Magazine> {
    @Query("SELECT new sio.devoir2magazine.controllers.dto.MagazineDTO(m.idMag, m.nomMag, s.nomSpe) " +
            "FROM Magazine m JOIN Specialite s ON m.numSpecialite = s.idSpe")
    List<MagazineDTO> getAllMagazines();
}