package org.example.favoriteservice.repository;

import org.example.favoriteservice.model.Omiljeno;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;
import java.util.Map;

public interface OmiljenoRepository extends JpaRepository<Omiljeno, Integer> {

    //@Query("Select o from Omiljeno o where o.aktivno = :status")
    List<Omiljeno> findByAktivno(int status);

    @Query("Select o from Omiljeno o where o.korisnik.idKorisnik = :idKorisnika")
    List<Omiljeno> findByIdKorisnikAndAktivno(Integer idKorisnika, int i);

    @Query("Select o from Omiljeno o where o.destinacija.idDestinacije = :idDestinacija")
    List<Omiljeno> findByIdDestinacijaAndAktivno(Integer idDestinacija, int i);

    @Query("Select o from Omiljeno o where o.korisnik.idKorisnik =:idKorisnika")
    List<Omiljeno> findByIdKorisnik(Integer idKorisnika);

    @Query("Select o from Omiljeno o where o.korisnik.email =:email and o.destinacija.idDestinacije = :idDestinacije")
    Omiljeno findByEmailAndIdDestinacije(String email, Integer idDestinacije);

}
