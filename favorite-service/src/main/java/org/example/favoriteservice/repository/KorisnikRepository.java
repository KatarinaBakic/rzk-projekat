package org.example.favoriteservice.repository;

import org.example.favoriteservice.model.Korisnik;
import org.springframework.data.jpa.repository.JpaRepository;

public interface KorisnikRepository extends JpaRepository<Korisnik, Integer>{

    Korisnik findByEmail(String email);

}