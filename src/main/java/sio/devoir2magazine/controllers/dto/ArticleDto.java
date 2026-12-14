package sio.devoir2magazine.controllers.dto;

public class ArticleDto {
    private Integer idArticle;
    private String titreArticle;
    private Integer nbFeuillets;
    private String nomPigiste;
    private Double prixFeuillet;

    public ArticleDto(Integer idArticle, String titreArticle, Integer nbFeuillets, String nomPigiste, Double prixFeuillet) {
        this.idArticle = idArticle;
        this.titreArticle = titreArticle;
        this.nbFeuillets = nbFeuillets;
        this.nomPigiste = nomPigiste;
        this.prixFeuillet = prixFeuillet;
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

    public void setIdArticle(Integer idArticle) {
        this.idArticle = idArticle;
    }

    public void setTitreArticle(String titreArticle) {
        this.titreArticle = titreArticle;
    }

    public void setNbFeuillets(Integer nbFeuillets) {
        this.nbFeuillets = nbFeuillets;
    }

    public void setNomPigiste(String nomPigiste) {
        this.nomPigiste = nomPigiste;
    }

    public void setPrixFeuillet(Double prixFeuillet) {
        this.prixFeuillet = prixFeuillet;
    }
}
