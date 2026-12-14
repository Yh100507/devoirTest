package sio.devoir2magazine.controllers.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import sio.devoir2magazine.controllers.entities.Magazine;

import java.util.List;

@Repository
public interface MagazineRepository extends JpaRepository<Magazine, Integer>, JpaSpecificationExecutor<Magazine> {
//1)	La liste de tous les magazines (numéro + nom du magazine + nom de la spécialité)
    @Query("select new sio.devoir2magazine.controllers.dto.MagazineDto(m.idMag, m.nomMag, s.nomSpe) FROM Magazine m JOIN Specialite s on m.numSpecialite = s.idSpe")
    List<sio.devoir2magazine.controllers.dto.MagazineDto> findAllMagazinesWithSpecialite();


}
