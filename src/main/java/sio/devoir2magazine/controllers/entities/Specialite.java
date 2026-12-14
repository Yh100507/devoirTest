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
@Table(name = "specialite")
public class Specialite implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @Column(name = "idSpe", nullable = false)
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer idSpe;

    @Column(name = "nomSpe", nullable = false)
    private String nomSpe;

}
