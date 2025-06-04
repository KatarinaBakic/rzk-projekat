package org.example.onlineagencyservice.controller;

import lombok.AllArgsConstructor;
import org.example.onlineagencyservice.dto.DestinacijaDTO;
import org.example.onlineagencyservice.dto.OmiljenoDTO;
import org.example.onlineagencyservice.feign.FavoriteServiceProxy;
import org.example.onlineagencyservice.feign.TravelServiceProxy;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@RestController
@AllArgsConstructor
public class OnlineAgencyController {

    private final TravelServiceProxy tsProxy;
    private final FavoriteServiceProxy fsProxy;

    @GetMapping("/ukupnoDestinacijaKategorije/{nazivKategorije}")
    public String ukupnoDestinacijeZaKategoriju(@PathVariable String nazivKategorije){

        List<DestinacijaDTO> destinacije = tsProxy.prikaziDestinacijeKategorije(nazivKategorije);

        String poruka = "Ukupno je " + destinacije.size() + " destinacije(destinacija) za kategoriju ciji je naziv: "+ nazivKategorije;
        return poruka;
    }

    @GetMapping("/naziviDestinacijaKategorije/{nazivKategorije}")
    public List<String> naziviDestinacijaKategorije(@PathVariable String nazivKategorije){

        List<DestinacijaDTO> destinacije = tsProxy.prikaziDestinacijeKategorije(nazivKategorije);
        if(destinacije == null) {
            return null;
        }

        List<String> naziviDestinacija = destinacije.stream()
                .map(d -> d.getNaziv())
                .distinct()
                .collect(Collectors.toList());

        return naziviDestinacija;
    }

    @PostMapping("/novi")
    public Object dodajNoviZapis(@RequestBody Map<String, Object> requestBody){
        //System.out.println(requestBody);
        ResponseEntity<?> novi = fsProxy.dodajNoviZapis(requestBody);
        if(novi.getStatusCode() == HttpStatus.OK) {
            System.out.println("TU SAM");
            Object omiljeno = novi.getBody();
            System.out.println(novi);
            return omiljeno;
        }
        System.out.println("TU niSAM");
        return null;

    }

    @GetMapping("/korisnici/omiljenaDestinacija/{idDestinacija}")
    public List<String> listaKorisnikaOmiljenihDestinacija(@PathVariable Integer idDestinacija){

        List<OmiljenoDTO> omiljeno = fsProxy.sviAktivniOmiljeniZaDestinaciju(idDestinacija);

        if(omiljeno == null) {
            System.out.println("Nema omiljenih");
            return null;
        }

        List<String> emailAdrese = omiljeno.stream()
                .map(o -> o.getKorisnik().getEmail())
                .distinct()
                .collect(Collectors.toList());

        return emailAdrese;
    }

}
