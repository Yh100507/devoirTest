package sio.devoir2magazine.controllers.dto;

public class MagazineDto {
    private Integer idMagazine;
    private String nomMagazine;
    private String nomSpecialite;


    public MagazineDto(Integer idMagazine, String nomMagazine, String nomSpecialite) {
        this.idMagazine = idMagazine;
        this.nomMagazine = nomMagazine;
        this.nomSpecialite = nomSpecialite;
    }

    public Integer getIdMagazine() {
        return idMagazine;
    }

    public String getNomMagazine() {
        return nomMagazine;
    }

    public String getNomSpecialite() {
        return nomSpecialite;
    }
}
