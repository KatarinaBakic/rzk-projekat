package org.example.favoriteservice.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "omiljeno")
public class Omiljeno {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "idOmiljeno", nullable = false)
    private Integer idOmiljeno;

    private Integer aktivno;

    @ManyToOne
    @JoinColumn(name="idDestinacije")
    private Destinacija destinacija;

    //bi-directional many-to-one association to Korisnik
    @ManyToOne
    @JoinColumn(name="idKorisnik")
    private Korisnik korisnik;

}
