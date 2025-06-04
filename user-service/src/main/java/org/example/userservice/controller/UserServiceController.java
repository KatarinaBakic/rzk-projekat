package org.example.userservice.controller;

import lombok.AllArgsConstructor;
import org.example.userservice.exceptions.NotValidateParamsException;
import org.example.userservice.model.Korisnik;
import org.example.userservice.service.UserServiceService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/auth")
@AllArgsConstructor
public class UserServiceController {

    private final UserServiceService userService;

    @PostMapping("/login")
    public ResponseEntity<String> login(@RequestBody Korisnik loginRequest ) {

        //System.out.println(loginRequest.getIme());
        if(loginRequest.getEmail() == null || loginRequest.getEmail() == ""){
            throw new NotValidateParamsException("Nisu ispravni parametri u telu zahteva: email za login je obavezan!");
        }

        if(loginRequest.getSifra() == null || loginRequest.getSifra() == "") {
            throw new NotValidateParamsException("Nisu ispravni parametri u telu zahteva: sifra za login je obavezna!");
        }

        String token = userService.login(loginRequest.getEmail(), loginRequest.getSifra());
        return ResponseEntity.status(HttpStatus.OK).body(token);

    }

    @PostMapping("/registracija")
    public ResponseEntity<Korisnik> registracija(@RequestBody Korisnik request) {
        Korisnik noviKorisnik = userService.registracija(request);
        return ResponseEntity.ok(noviKorisnik);
    }

    @GetMapping("/svi")
    public List<Korisnik> sviKorisnici(){
        List<Korisnik> korisnici = userService.sviKorisnici();
        return korisnici;
    }

    //brisemo zeljenog korisnika i njemu omiljene zapise
    @PostMapping("/obrisiKorisnika/{email}")
    public ResponseEntity<String> obrisiKorisnika(@PathVariable String email) {
        return ResponseEntity.ok(userService.obrisiKorisnika(email));
    }

}
