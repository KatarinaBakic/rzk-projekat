package org.example.travelservice.repository;

import jakarta.validation.constraints.Size;
import org.example.travelservice.model.Kategorija;
import org.springframework.data.jpa.repository.JpaRepository;

public interface KategorijaRepository extends JpaRepository<Kategorija, Integer> {
  Kategorija findByNaziv(String nazivKategorije);
}