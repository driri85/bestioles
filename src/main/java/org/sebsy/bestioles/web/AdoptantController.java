package org.sebsy.bestioles.web;

import org.sebsy.bestioles.service.AdoptantService;
import org.sebsy.bestioles.service.AnimalDto;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/personnes")
public class AdoptantController {

    private final AdoptantService service;

    public AdoptantController(AdoptantService service) {
        this.service = service;
    }

    @GetMapping("/{login}/animaux")
    public List<AnimalDto> animaux(@PathVariable String login) {
        return service.animauxDe(login);
    }
}
