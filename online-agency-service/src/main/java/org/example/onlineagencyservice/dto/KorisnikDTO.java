package org.example.onlineagencyservice.dto;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

import java.util.Date;

@Getter
@Setter
@Builder
public class KorisnikDTO {

    private String adresa;
    private Date datumRodjenja;
    private String email;
    private String ime;
    private String prezime;
}
