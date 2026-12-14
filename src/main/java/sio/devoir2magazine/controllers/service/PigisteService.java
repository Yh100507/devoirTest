package sio.devoir2magazine.controllers.service;

import org.springframework.stereotype.Service;
import sio.devoir2magazine.controllers.entities.Article;
import sio.devoir2magazine.controllers.repositories.PigisteRepository;

import java.util.List;

@Service
public class PigisteService {
    private final PigisteRepository pigisteRepository;
    private final sio.devoir2magazine.controllers.repositories.ArticleRepository articleRepository;

    public PigisteService(PigisteRepository pigisteRepository, sio.devoir2magazine.controllers.repositories.ArticleRepository articleRepository) {
        this.pigisteRepository = pigisteRepository;
        this.articleRepository = articleRepository;
    }
    public List<String> toutlesPigistes(String specialite) {
        return pigisteRepository.findNamesBySpecialite(specialite);
    }
    public Integer getNumeroPigiste(String nomPigiste) {
        return pigisteRepository.getIdPigisteByNom(nomPigiste);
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

