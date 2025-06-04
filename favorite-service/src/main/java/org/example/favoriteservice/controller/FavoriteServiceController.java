package org.example.favoriteservice.controller;

import lombok.AllArgsConstructor;
import org.example.favoriteservice.model.Omiljeno;
import org.example.favoriteservice.service.FavoriteServiceService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@AllArgsConstructor
public class FavoriteServiceController {

    private final FavoriteServiceService favoriteService;

    @GetMapping("/omiljeno")
    public List<Omiljeno> sveAktivniOmiljeni(){
        return favoriteService.sviOmiljeni();
    }

    @GetMapping("/omiljeno/destinacija/{idDestinacija}")
    public List<Omiljeno> sviAktivniOmiljeniZaDestinaciju(@PathVariable Integer idDestinacija){
        return favoriteService.sviAktivniOmiljeniZaDestinaciju(idDestinacija);
    }

    @PostMapping("/novi")
    public ResponseEntity<?> dodajNoviZapis(@RequestBody Map<String, Object> requestBody) {
        System.out.println("NOVI ZAPIS:");
        System.out.println(requestBody);
        Omiljeno novo = favoriteService.dodajNoviZapis(requestBody);
        if(novo != null ) {
            return ResponseEntity.status(HttpStatus.OK).body(novo);
        }

        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Neuspesno cuvanje novog zapisa");
    }

    // aktivno moze biti: -1/1, sa -1 zapis postaje neaktivan i nece biti prikazan u /omiljeno ako je neaktivan
    @PostMapping("/azurirajStatus/idOmiljeno/{idOmiljeno}/aktivno/{aktivno}")
    public ResponseEntity<Omiljeno> azurirajStatus(@PathVariable int idOmiljeno, @PathVariable int aktivno) {
        Omiljeno o = favoriteService.azurirajStatus(idOmiljeno, aktivno);
        return ResponseEntity.ok(o);
    }

    //za korisnika sa prosledjenom email adresom sve zapise postavlja na -1/1, zavisno od prosledjenog parametra
    @PostMapping("/azurirajStatus/emailKorisnika/{email}/aktivno/{aktivno}")
    public ResponseEntity<?> azurirajStatus(@PathVariable String email, @PathVariable int aktivno) {
        String poruka = favoriteService.azurirajStatusKorisnika(email, aktivno);
        return ResponseEntity.ok(poruka);
    }
}
