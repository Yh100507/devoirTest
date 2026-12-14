package sio.devoir2magazine.controllers.service;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Service;
import sio.devoir2magazine.controllers.entities.Article;
import sio.devoir2magazine.controllers.repositories.ArticleRepository;

import java.util.List;

@Service
public class pigisteService {
    private final sio.devoir2magazine.controllers.repositories.PigisteRepository pigisteRepository;
private final ArticleRepository articleRepository;
    public pigisteService(sio.devoir2magazine.controllers.repositories.PigisteRepository pigisteRepository, ArticleRepository articleRepository) {
        this.pigisteRepository = pigisteRepository;
        this.articleRepository = articleRepository;
    }

    public List<String> getPigistesByMagazineId(Integer idSpecialite) {
        return pigisteRepository.getPigistesByMagazineId(idSpecialite);
    }
    public void ajouterArticle(String nomArticle, Integer nbFeuillets, String nomPigiste, Integer idMagazine) {
        // 1. le numéro du pigiste
        Integer idPigiste = pigisteRepository.getIdPigisteByNom(nomPigiste);

        // 2. l'ENTITÉ Article
        Article article = new Article();
        article.setTitreArticle(nomArticle);
        article.setNbFeuillets(nbFeuillets);
        article.setNumPig(idPigiste);
        article.setNumMag(idMagazine);

        // 3. l'enregistrement
        articleRepository.save(article);
    }
}

