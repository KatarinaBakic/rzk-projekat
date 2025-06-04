package org.example.onlineagencyservice.feign;

import org.example.onlineagencyservice.dto.DestinacijaDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;

@FeignClient(name="travel-service")
public interface TravelServiceProxy {
    @GetMapping("/prikaziDestinacijeKategorije/{nazivKategorije}")
    public List<DestinacijaDTO> prikaziDestinacijeKategorije(@PathVariable String nazivKategorije);
}
