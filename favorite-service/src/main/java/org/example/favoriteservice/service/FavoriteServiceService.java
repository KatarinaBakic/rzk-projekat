package org.example.favoriteservice.service;

import lombok.RequiredArgsConstructor;
import org.example.favoriteservice.exceptions.AlreadyExistsException;
import org.example.favoriteservice.exceptions.NotExistsException;
import org.example.favoriteservice.exceptions.NotValidateParamsException;
import org.example.favoriteservice.model.Destinacija;
import org.example.favoriteservice.model.Korisnik;
import org.example.favoriteservice.model.Omiljeno;
import org.example.favoriteservice.repository.DestinacijaRepository;
import org.example.favoriteservice.repository.KorisnikRepository;
import org.example.favoriteservice.repository.OmiljenoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class FavoriteServiceService {

    private final OmiljenoRepository or;

    private final DestinacijaRepository dr;

    private final KorisnikRepository kr;

    public List<Omiljeno> sviOmiljeni() {
        int status = 1;

        return or.findByAktivno(status);
    }

    public Omiljeno azurirajStatus(int idOmiljeno, int aktivno) {
        if(or.findById(idOmiljeno).isEmpty()) {
            throw new NotValidateParamsException("Ne postoji zapis za prosledjeni id! ");
        }

        if(aktivno != -1 && aktivno != 1) {
            throw new NotValidateParamsException("Parametar za status aktivnosti je potrebno da bude -1/1 ");
        }

        Omiljeno o  = or.findById(idOmiljeno).get();
        o.setAktivno(aktivno);
        return or.save(o);
    }

    public String azurirajStatusKorisnika(String email, int aktivno) {

        if(kr.findByEmail(email) == null) {
            throw new NotExistsException("Ne postoji zapis za prosledjeni id korisnika! ");
        }

        if(aktivno != -1 && aktivno != 1) {
            throw new NotValidateParamsException("Parametar za status aktivnosti je potrebno da bude -1/1 ");
        }

        Integer idKorisnika     = kr.findByEmail(email).getIdKorisnik();
        List<Omiljeno> omiljeno = or.findByIdKorisnik(idKorisnika);
        if(omiljeno.isEmpty()) {
            throw new NotExistsException("Ne postoje zapisi za datog korisnika");
        }

        for (Omiljeno om : omiljeno) {
            om.setAktivno(aktivno);
            or.save(om);
        }

        String poruka = "Uspesno su azurirani zapisis za korisnika ciji je id: " + idKorisnika ;
        return poruka;
    }

    public Omiljeno dodajNoviZapis(Map<String, Object> requestBody) {
        if(!requestBody.containsKey("email") || requestBody.get("email") == "") {
            throw new NotValidateParamsException("Nedostaje podatak za email");
        }

        if(!requestBody.containsKey("idDestinacije") || requestBody.get("idDestinacije") == "") {
            throw new NotValidateParamsException("Nedostaje podatak za idDestinacije");
        }

        if(!requestBody.containsKey("aktivno") || requestBody.get("aktivno") == "" || (Integer.parseInt(requestBody.get("aktivno").toString()) != -1 && Integer.parseInt(requestBody.get("aktivno").toString()) != 1)) {
            throw new NotValidateParamsException("Nedostaje podatak o statusu aktivnosti: -1/1 ");
        }

        String email 		  = requestBody.get("email").toString();
        Integer idDestinacije = Integer.parseInt(requestBody.get("idDestinacije").toString());
        Integer aktivno 	  = Integer.parseInt(requestBody.get("aktivno").toString());

        if(kr.findByEmail(email) == null) {
            throw new NotExistsException("Trazeni korisnik sa prosledjenom email adresom ne postoji!");
        }

        if(dr.findById(idDestinacije).isEmpty()) {
            throw new NotExistsException("Trazena destinacija sa prosledjenom vrednoscu za id ne postoji!");
        }

        //ako vec postoji zapis proveriti da li je neaktivan ili aktivan, ako je neaktivan azurirati da bude aktivan
        if(or.findByEmailAndIdDestinacije(email, idDestinacije) != null) {
            Omiljeno postojeci =  or.findByEmailAndIdDestinacije(email, idDestinacije);

            if(postojeci.getAktivno() != aktivno) {
                postojeci.setAktivno(aktivno); //menjamo status postojeceg zapis

                return or.save(postojeci);
            }else{
                throw new AlreadyExistsException("Zapis vec postoji!");
            }
        }

        Korisnik k 	  = kr.findByEmail(email);
        Destinacija d = dr.findById(idDestinacije).get();

        Omiljeno novi = new Omiljeno();
        novi.setAktivno(aktivno);
        novi.setDestinacija(d);
        novi.setKorisnik(k);

        return or.save(novi);
    }

    public List<Omiljeno> sviAktivniOmiljeniZaDestinaciju(Integer idDestinacija) {
        List<Omiljeno> listaOmiljenih = or.findByIdDestinacijaAndAktivno(idDestinacija, 1);

        if(listaOmiljenih.isEmpty()) {
            throw new NotExistsException("Ne postoje zapisi za trazenu destinaciju ciji je id: " + idDestinacija +" !");
        }

        return listaOmiljenih;
    }

    public List<Omiljeno> sviAktivniOmiljeniZaKorisnika(String email) {
        Integer idKorisnika = kr.findByEmail(email).getIdKorisnik();
        List<Omiljeno> listaOmiljenih = or.findByIdKorisnikAndAktivno(idKorisnika, 1);

        if(listaOmiljenih.isEmpty()) { //@TODO: Dopuniti
            throw new NotValidateParamsException("Ne postoje zapisi za trazenog korisnika ciji je email: " + email +" !");
        }

        return listaOmiljenih;
    }

}
