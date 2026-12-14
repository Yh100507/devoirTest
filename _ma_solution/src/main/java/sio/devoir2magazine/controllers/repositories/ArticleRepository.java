package sio.devoir2magazine.controllers.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import sio.devoir2magazine.controllers.dto.ArticleDTO;
import sio.devoir2magazine.controllers.entities.Article;

import java.util.List;
@Repository
public interface ArticleRepository extends JpaRepository<Article, Integer>, JpaSpecificationExecutor<Article> {

    @Query("SELECT new sio.devoir2magazine.controllers.dto.ArticleDTO(a.idArticle, a.titreArticle, a.nbFeuillets, p.nomPigiste, p.prixFeuillet) " +
            "FROM Article a JOIN Pigiste p ON a.numPig = p.idPigiste " +
            "WHERE a.numMag = :numMagazine")
    List<ArticleDTO> getArticlesByMagazineId(@Param("numMagazine") Integer numMagazine);

// on veux 3)	Le montant du magazine (somme des montants de tous les articles)
    @Query("SELECT SUM(a.nbFeuillets * p.prixFeuillet) " +
            "FROM Article a JOIN Pigiste p ON a.numPig = p.idPigiste " +
            "WHERE a.numMag = :numMagazine")
    Double getMontantMagazine(@Param("numMagazine") Integer numMagazine);
}