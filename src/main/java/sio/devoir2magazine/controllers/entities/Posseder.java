package sio.devoir2magazine.controllers.entities;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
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
@Table(name = "posseder")
public class Posseder implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @Column(name = "numSpe", nullable = false)
    private Integer numSpe;

    @Id
    @Column(name = "numPig", nullable = false)
    private Integer numPig;

}
