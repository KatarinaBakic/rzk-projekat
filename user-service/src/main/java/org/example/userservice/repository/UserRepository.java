package org.example.userservice.repository;

import org.example.userservice.model.Korisnik;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<Korisnik, Integer> {

    Korisnik findByImeAndSifra(String ime, String sifra);
    Korisnik findByEmail(String email);
    Korisnik findByEmailAndSifra(String email, String sifra);
}