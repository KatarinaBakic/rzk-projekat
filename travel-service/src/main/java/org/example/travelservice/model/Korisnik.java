package org.example.travelservice.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
import java.util.LinkedHashSet;
import java.util.Set;

@Getter
@Setter
@Entity
@Table(name = "korisnik")
public class Korisnik {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "idKorisnik", nullable = false)
    private Integer idKorisnik;

    @Size(max = 50)
    @Column(name = "ime", length = 50)
    private String ime;

    @Size(max = 50)
    @Column(name = "prezime", length = 50)
    private String prezime;

    @Size(max = 50)
    @Column(name = "adresa", length = 50)
    private String adresa;

    @Size(max = 50)
    @Column(name = "email", length = 50)
    private String email;

    @Column(name = "datumRodjenja")
    private LocalDate datumRodjenja;

    @Size(max = 45)
    @NotNull
    @Column(name = "sifra", nullable = false, length = 45)
    private String sifra;
}