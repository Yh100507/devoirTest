package sio.devoir2magazine.controllers.entities;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;
import lombok.experimental.SuperBuilder;

import java.io.Serializable;

@Entity
@Getter
@Setter
@ToString
@SuperBuilder
@NoArgsConstructor
@Table(name = "article")
public class Article implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @Column(name = "idArticle", nullable = false)
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer idArticle;

    @Column(name = "titreArticle", nullable = false)
    private String titreArticle;

    @Column(name = "nbFeuillets", nullable = false)
    private Integer nbFeuillets;

    @Column(name = "numPig", nullable = false)
    private Integer numPig;

    @Column(name = "numMag", nullable = false)
    private Integer numMag;

}
