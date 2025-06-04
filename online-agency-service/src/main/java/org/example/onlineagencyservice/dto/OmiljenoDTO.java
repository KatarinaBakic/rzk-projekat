package org.example.onlineagencyservice.dto;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Builder
public class OmiljenoDTO {

    private int aktivno;
    private KorisnikDTO korisnik;
}
