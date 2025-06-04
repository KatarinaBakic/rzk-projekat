package org.example.travelservice.service;

import lombok.RequiredArgsConstructor;
import org.example.travelservice.exceptions.*;
import org.example.travelservice.model.Destinacija;
import org.example.travelservice.model.Kategorija;
import org.example.travelservice.repository.DestinacijaRepository;
import org.example.travelservice.repository.KategorijaRepository;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class TravelServiceService {

    private final DestinacijaRepository dr;

    private final KategorijaRepository kr;

    public Destinacija dodajNovuDestinaciju(@RequestBody Map<String, Object> requestBody) {
        System.out.println(requestBody);
        if(!requestBody.containsKey("naziv") || requestBody.get("naziv") == ""){
            System.out.println(1);
            throw new NotValidateParamsException("Nedostaje podatak za naziv");
        }

        if(!requestBody.containsKey("opis") || requestBody.get("opis") == ""){
            System.out.println(2);
            throw new NotValidateParamsException("Nedostaje podatak za opis");
        }

        if(!requestBody.containsKey("kratakOpis") || requestBody.get("kratakOpis") == ""){
            System.out.println(3);
            throw new NotValidateParamsException("Nedostaje podatak za kratakOpis");
        }

        if(!requestBody.containsKey("kategorija") || requestBody.get("kategorija") == ""){
            System.out.println(4);
            throw new NotValidateParamsException("Nedostaje podatak o nazivu kategorije");
        }

        String naziv 		   = requestBody.get("naziv").toString();
        String opis  		   = requestBody.get("opis").toString();
        String nazivKategorije = requestBody.get("kategorija").toString();
        String kratakOpis 	   = requestBody.get("kratakOpis").toString();

        if(kr.findByNaziv(nazivKategorije) == null) {
            System.out.println(6);
            throw new NotValidateParamsException("Trazena kategorija sa prosledjenim nazivom ne postoji!");
        }

        Kategorija k = kr.findByNaziv(nazivKategorije);

        if(dr.findByNazivAndIdKategorija(naziv, k.getIdKategorija()) != null) {
            throw new DestinationsAlreadyExists("Postoji destinacija sa datim nazivom!");
        }

        Destinacija nova = new Destinacija();

        nova.setNaziv(naziv);
        nova.setKratakOpis(kratakOpis);
        nova.setOpis(opis);
        nova.setKategorija(k);

        return dr.save(nova);
    }

    public List<Destinacija> sveDestinacije() {
        return dr.findAll();
    }

    public List<Kategorija> sveKategorijeDestinacije() {
        return kr.findAll();
    }

    public Destinacija prikaziDestinacijuZaId(int idDestinacije) {

        if(dr.findById(idDestinacije).isEmpty()) {
            throw new DestinationsNotExistsException("Ne postoji destinacija za dati id");
        }

        Destinacija destinacija = dr.findById(idDestinacije).get();
        return destinacija;
    }

    public List<Destinacija> prikaziDestinacijeKategorije(String nazivKategorije) {

        if(kr.findByNaziv(nazivKategorije) == null) {
            throw new DestinationsNotExistsException("Ne postoji destinacija za datu kategoriju");
        }

        Integer idKategorija = kr.findByNaziv(nazivKategorije).getIdKategorija();
        List<Destinacija> destinacije = dr.findByKategorija(idKategorija);

        return destinacije;
    }

    public Kategorija dodajNovuKategoriju(Kategorija requestBody) {
        if(requestBody.getNaziv() == null || requestBody.getNaziv() == "") {
            throw new NotValidateParamsException("Nedostaje podatak za naziv kategorije");
        }

        if(requestBody.getOpis() == null || requestBody.getOpis() == "") {
            throw new NotValidateParamsException("Nedostaje podatak za opis kategorije");
        }

        String nazivKategorije = requestBody.getNaziv();

        if(kr.findByNaziv(nazivKategorije) != null) {
            throw new CategoryAlreadyExists("Kategorija destinacije vec postoji");
        }

        Kategorija nova = new Kategorija();
        nova.setNaziv(nazivKategorije);
        nova.setOpis(requestBody.getOpis());

        return kr.save(nova);
    }

    public Kategorija azurirajKategoriju(int idKategorija, Map<String, Object> requestBody) {

        Kategorija k = kr.findById(idKategorija).get();
        if(k == null) {
            throw new CategoryNotExistsException("Kategorija za prosledjeni id ne postoji! ");
        }

        if(requestBody.containsKey("naziv")  && requestBody.get("naziv") != "") {

            String naziv = requestBody.get("naziv").toString();
            if(kr.findByNaziv(naziv) != null) {
                throw new NotValidateParamsException("Kategorija sa datim nazivom vec postoji! ");
            }

            k.setNaziv(naziv);
        }

        if(requestBody.containsKey("opis") ) {
            k.setOpis(requestBody.get("opis").toString());
        }

        return kr.save(k);
    }
}
