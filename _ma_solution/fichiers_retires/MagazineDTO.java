package sio.devoir2magazine.controllers.dto;

public class MagazineDTO {
    private Integer idMagazine;
    private String nomMagazine;
    private String nomSpecialite;

    public MagazineDTO(Integer idMagazine, String nomMagazine, String nomSpecialite) {
        this.idMagazine = idMagazine;
        this.nomMagazine = nomMagazine;
        this.nomSpecialite = nomSpecialite;
    }

    public Integer getIdMagazine() {
        return idMagazine;
    }

    public void setIdMagazine(Integer idMagazine) {
        this.idMagazine = idMagazine;
    }

    public String getNomMagazine() {
        return nomMagazine;
    }

    public void setNomMagazine(String nomMagazine) {
        this.nomMagazine = nomMagazine;
    }

    public String getNomSpecialite() {
        return nomSpecialite;
    }

    public void setNomSpecialite(String nomSpecialite) {
        this.nomSpecialite = nomSpecialite;
    }
}



