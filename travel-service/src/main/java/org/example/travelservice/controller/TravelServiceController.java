package org.example.travelservice.controller;


import jakarta.validation.constraints.Min;
import lombok.AllArgsConstructor;
import org.example.travelservice.model.Destinacija;
import org.example.travelservice.model.Kategorija;
import org.example.travelservice.service.TravelServiceService;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@Validated
@RestController
@AllArgsConstructor
public class TravelServiceController {

    private final TravelServiceService travelService;

    @GetMapping("/sveDestinacije")
    public List<Destinacija> sveDestinacije(){
        return travelService.sveDestinacije();
    }

    @GetMapping("/sveKategorijeDestinacije")
    public List<Kategorija> sveKategorijeDestinacije(){
        return travelService.sveKategorijeDestinacije();
    }

    @GetMapping("/prikaziDestinaciju/{idDestinacije}")
    public Destinacija prikaziDestinacijuZaId(@PathVariable @Min(value=0, message="id destinacije mora biti nenegativan ceo broj") int idDestinacije) {
        return travelService.prikaziDestinacijuZaId(idDestinacije);
    }

    @GetMapping("/prikaziDestinacijeKategorije/{nazivKategorije}")
    public List<Destinacija> prikaziDestinacijeKategorije(@PathVariable String nazivKategorije) {
        return travelService.prikaziDestinacijeKategorije(nazivKategorije);
    }

    @PostMapping("/dodajNovuDestinaciju")
    public ResponseEntity<Destinacija> dodajNovuDestinaciju(@RequestBody Map<String, Object> requestBody) {
        Destinacija novaDestinacija = travelService.dodajNovuDestinaciju(requestBody);
        return ResponseEntity.ok(novaDestinacija);
    }

    @PostMapping("/dodajNovuKategoriju")
    public ResponseEntity<?> dodajNovuKategoriju(@RequestBody Kategorija requestBody) {
        Kategorija novaKategorija = travelService.dodajNovuKategoriju(requestBody);

        if(novaKategorija != null && novaKategorija.getIdKategorija() >-1)
            return ResponseEntity.ok(novaKategorija);
        else
            return ResponseEntity.badRequest().body("Cuvanje nove kategorije je neuspesno! ");
    }

    @PostMapping("/azuriraj/kategorija/{idKategorija}")
    public ResponseEntity<?> azurirajKategoriju(@PathVariable @Min(value=0, message="id kategorije mora biti nenegativan ceo broj") int idKategorija, @RequestBody Map<String, Object> requestBody) {

        Kategorija azurirano = travelService.azurirajKategoriju(idKategorija, requestBody);
        if(azurirano != null)
            return ResponseEntity.ok().body("Kategorija je uspesno azurirana");
        else
            return ResponseEntity.badRequest().body("Azuriranje kategorije je neuspesno! ");
    }
}
