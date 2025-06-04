package org.example.userservice.repository;

import org.example.userservice.model.Omiljeno;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface OmiljenoRepository  extends JpaRepository<Omiljeno, Integer> {

    @Query("Select o from Omiljeno o where o.korisnik.idKorisnik =:idKorisnik")
    List<Omiljeno> findByIdKorisnik(int idKorisnik);
}
