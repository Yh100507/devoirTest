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
@Table(name = "magazine")
public class Magazine implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @Column(name = "idMag", nullable = false)
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer idMag;

    @Column(name = "nomMag", nullable = false)
    private String nomMag;

    @Column(name = "numSpecialite", nullable = false)
    private Integer numSpecialite;

}
