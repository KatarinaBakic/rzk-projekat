package org.example.onlineagencyservice.feign;

import org.example.onlineagencyservice.dto.OmiljenoDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;
import java.util.Map;

@FeignClient(name="favorite-service")
public interface FavoriteServiceProxy {
    @GetMapping("/omiljeno/destinacija/{idDestinacija}")
    public List<OmiljenoDTO> sviAktivniOmiljeniZaDestinaciju(@PathVariable Integer idDestinacija);

    @PostMapping("/novi")
    public ResponseEntity<?> dodajNoviZapis(@RequestBody Map<String, Object> requestBody);
}
