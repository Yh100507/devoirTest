package sio.devoir2magazine.controllers.service;

import org.springframework.stereotype.Service;
import sio.devoir2magazine.controllers.repositories.ArticleRepository;

import java.util.List;

@Service
public class ArticleService {
    private final sio.devoir2magazine.controllers.repositories.ArticleRepository articleRepository;

    public ArticleService(sio.devoir2magazine.controllers.repositories.ArticleRepository articleRepository) {
        this.articleRepository = articleRepository;
    }
    public List<sio.devoir2magazine.controllers.dto.ArticleDTO> toutlesArticles(Integer numMagazine) {
        return articleRepository.getArticlesByMagazineId(numMagazine);
    }
    public double getMontantMagazine(Integer numMagazine) {
        return articleRepository.getMontantMagazine(numMagazine);
    }


}
