package org.example.travelservice.repository;

import org.example.travelservice.model.Destinacija;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface DestinacijaRepository extends JpaRepository<Destinacija, Integer> {
    @Query("Select d from Destinacija d where d.kategorija.idKategorija =:idKategorija")
    List<Destinacija> findByKategorija(Integer idKategorija);

    @Query("Select d from Destinacija d where d.naziv =:naziv and d.kategorija.idKategorija =:idKategorija")
    Destinacija findByNazivAndIdKategorija(String naziv, int idKategorija);
}