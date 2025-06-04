package org.example.onlineagencyservice.dto;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Builder
public class DestinacijaDTO {

    private String kratakOpis;
    private String naziv;
    private String opis;
    private KategorijaDTO kategorija;
}
