package sio.devoir2magazine.controllers.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import sio.devoir2magazine.controllers.dto.ArticleDto;
import sio.devoir2magazine.controllers.entities.Article;

import java.util.List;

@Repository
public interface ArticleRepository extends JpaRepository<Article, Integer>, JpaSpecificationExecutor<Article> {
    //1)	La liste des articles du magazine sélectionné
    @Query("select new sio.devoir2magazine.controllers.dto.ArticleDto(a.idArticle, a.titreArticle,a.nbFeuillets,p.nomPigiste,p.prixFeuillet) FROM Article a JOIN Pigiste p on a.numPig = p.idPigiste where a.numMag = :numMag"
    )
    List<ArticleDto> findAllArticlesWithPigiste(@Param("numMag") Integer numMag);
    @Query("select sum(a.nbFeuillets * p.prixFeuillet) FROM Article a JOIN Pigiste p on a.numPig = p.idPigiste where a.numMag = :numMag")
    Double findTotalAmountByMagazineId(@Param("numMag") Integer numMag);
}
