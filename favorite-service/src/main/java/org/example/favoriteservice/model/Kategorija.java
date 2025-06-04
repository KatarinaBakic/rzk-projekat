package org.example.favoriteservice.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@Entity
@Table(name = "kategorija")
public class Kategorija {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "idKategorija", nullable = false)
    private Integer idKategorija;

    @Size(max = 64)
    @Column(name = "naziv", length = 64)
    private String naziv;

    @Size(max = 256)
    @Column(name = "opis", length = 256)
    private String opis;

    @JsonIgnore
    @OneToMany(mappedBy="kategorija")
    private List<Destinacija> destinacijas;
}