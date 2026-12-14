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
@Table(name = "pigiste")
public class Pigiste implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @Column(name = "idPigiste", nullable = false)
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer idPigiste;

    @Column(name = "nomPigiste", nullable = false)
    private String nomPigiste;

    @Column(name = "prixFeuillet", nullable = false)
    private Double prixFeuillet;

}
