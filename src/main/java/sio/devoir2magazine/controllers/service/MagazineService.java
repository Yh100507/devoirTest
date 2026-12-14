package sio.devoir2magazine.controllers.service;

import org.springframework.stereotype.Service;
import sio.devoir2magazine.controllers.repositories.MagazineRepository;

import java.util.List;

@Service
public class MagazineService {
    private final MagazineRepository magazineRepository;


    public MagazineService(MagazineRepository magazineRepository) {
        this.magazineRepository = magazineRepository;
    }
    public List<sio.devoir2magazine.controllers.dto.MagazineDto> getAllMagazines() {
        return magazineRepository.findAllMagazinesWithSpecialite();
    }
}
