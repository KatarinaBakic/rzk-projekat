package org.example.favoriteservice.repository;

import org.example.favoriteservice.model.Destinacija;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DestinacijaRepository extends JpaRepository<Destinacija, Integer> {

    Destinacija findByNaziv(String nazivDestinacije);
}
