package sio.devoir2magazine.controllers.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;
import sio.devoir2magazine.controllers.entities.Specialite;

@Repository
public interface SpecialiteRepository extends JpaRepository<Specialite, Integer>, JpaSpecificationExecutor<Specialite> {

}
