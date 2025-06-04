package org.example.userservice.service;

import lombok.RequiredArgsConstructor;
import org.example.userservice.exceptions.NotValidateParamsException;
import org.example.userservice.exceptions.UserAlreadyExistsException;
import org.example.userservice.model.Korisnik;
import org.example.userservice.model.Omiljeno;
import org.example.userservice.repository.OmiljenoRepository;
import org.example.userservice.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UserServiceService {

    private final UserRepository userRepository;
    private final OmiljenoRepository omiljenoRepository;

    public String login(String email, String sifra) {
        Korisnik korisnik = userRepository.findByEmailAndSifra(email, sifra);

        if(korisnik != null) {
            return "Uspesno je ulogovan korisnik ciji je id: " + korisnik.getIdKorisnik();
        }

        return "Neuspesan login korisnika ";
    }

    public Korisnik registracija(Korisnik request) {

        if(request == null || request.getIme() == null || request.getIme() ==""
                || request.getPrezime() == null || request.getPrezime() ==""
                || request.getEmail() == null || request.getEmail() ==""
                || request.getSifra() == null || request.getSifra() =="" ) {
            throw new NotValidateParamsException("Obavezna su polja: ime, prezime, email i sifra, dok su adresa i datum rodjenja opcioni! Molimo Vas proverite da li ste uneli sve podatke za registraciju. ");
        }

        // Provera da li email vec postoji
        if (userRepository.findByEmail(request.getEmail()) != null) {
            throw new UserAlreadyExistsException("Korisnicki podaci vec postoje!");
        }

        Korisnik noviKorisnik = new Korisnik();
        noviKorisnik.setIme(request.getIme());
        noviKorisnik.setEmail(request.getEmail());
        noviKorisnik.setSifra(request.getSifra());
        noviKorisnik.setPrezime(request.getPrezime());

        if(request.getDatumRodjenja() != null)
            noviKorisnik.setDatumRodjenja(request.getDatumRodjenja());
        if(request.getAdresa() != null)
            noviKorisnik.setAdresa(request.getAdresa());

        return userRepository.save(noviKorisnik);
    }

    public List<Korisnik> sviKorisnici() {
        return userRepository.findAll();
    }

    public String obrisiKorisnika(String email) {
        System.out.println(userRepository.findByEmail(email));
        if(userRepository.findByEmail(email) == null) {
            throw new NotValidateParamsException("Nije validan email, korisnik ne postoji!");
        }

        Korisnik korisnik = userRepository.findByEmail(email);
        if(omiljenoRepository.findByIdKorisnik(korisnik.getIdKorisnik()) != null){
            List<Omiljeno> listaOmiljenih = omiljenoRepository.findByIdKorisnik(korisnik.getIdKorisnik());

            for (Omiljeno omiljeno : listaOmiljenih) {
                omiljenoRepository.delete(omiljeno);
            }
        }

        userRepository.delete(korisnik);
        return "Uspesno je obrisan korisnik i zapisi koji su njemu bili omiljeni!";
    }

}
