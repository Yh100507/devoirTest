package sio.devoir2magazine.controllers.service;

import org.springframework.stereotype.Service;
import sio.devoir2magazine.controllers.dto.ArticleDto;

import java.util.List;

@Service
public class ArticleService {
    private final sio.devoir2magazine.controllers.repositories.ArticleRepository articleRepository;


    public ArticleService(sio.devoir2magazine.controllers.repositories.ArticleRepository articleRepository) {
        this.articleRepository = articleRepository;
    }
    public java.util.List<sio.devoir2magazine.controllers.dto.ArticleDto> getArticlesByMagazineId(Integer numMagazine) {
        return articleRepository.findAllArticlesWithPigiste(numMagazine);
    }
    public List<ArticleDto> getArticlesByMagazine(Integer numMagazine) {
        return articleRepository.findAllArticlesWithPigiste(numMagazine);
    }
    public Double getMontantMagazine(Integer numMagazine) {
        return articleRepository.findTotalAmountByMagazineId(numMagazine);
    }

}
