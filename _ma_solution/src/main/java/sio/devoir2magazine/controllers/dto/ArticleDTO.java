package sio.devoir2magazine.controllers.dto;

public class ArticleDTO {
    private Integer idArticle;
    private String titreArticle;
    private Integer nbFeuillets;
    private String nomPigiste;
    private Double prixFeuillet;

    public ArticleDTO(Integer idArticle, String titreArticle, Integer nbFeuillets, String nomPigiste, Double prixFeuillet) {
        this.idArticle = idArticle;
        this.titreArticle = titreArticle;
        this.nbFeuillets = nbFeuillets;
        this.nomPigiste = nomPigiste;
        this.prixFeuillet = prixFeuillet;
    }

    public ArticleDTO(String nomArticle, Integer nbFeuillets, String nomPigiste, Integer idMagazine) {
    }

    public Integer getIdArticle() {
        return idArticle;
    }

    public String getTitreArticle() {
        return titreArticle;
    }

    public Integer getNbFeuillets() {
        return nbFeuillets;
    }

    public String getNomPigiste() {
        return nomPigiste;
    }

    public Double getPrixFeuillet() {
        return prixFeuillet;
    }
}