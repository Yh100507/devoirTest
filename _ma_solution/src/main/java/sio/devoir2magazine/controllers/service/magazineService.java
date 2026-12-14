package sio.devoir2magazine.controllers.service;

import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Service;
import sio.devoir2magazine.controllers.dto.MagazineDTO;

import java.util.List;

@Service
public class magazineService {
    private final sio.devoir2magazine.controllers.repositories.MagazineRepository magazineRepository;

    public magazineService(sio.devoir2magazine.controllers.repositories.MagazineRepository magazineRepository) {
        this.magazineRepository = magazineRepository;
    }

    public List<MagazineDTO> toutlesMagazines() {
        return magazineRepository.getAllMagazines();
    }
}



