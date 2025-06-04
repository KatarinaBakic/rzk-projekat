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
public class Destinacija {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "idDestinacije", nullable = false)
    private Integer idDestinacije;

    @ManyToOne
    @JoinColumn(name = "idKategorija")
  //  private Kategorija idKategorija;
    private Kategorija kategorija;


    @Size(max = 50)
    @Column(name = "naziv", length = 50)
    private String naziv;

    @Size(max = 50)
    @Column(name = "kratakOpis", length = 50)
    private String kratakOpis;

    @Size(max = 256)
    @Column(name = "opis", length = 256)
    private String opis;


    @JsonIgnore
    //bi-directional many-to-one association to Omiljeno
    @OneToMany(mappedBy="destinacija")
    private List<Omiljeno> omiljenos;

}
