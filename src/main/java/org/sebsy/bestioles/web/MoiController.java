package org.sebsy.bestioles.web;

import org.sebsy.bestioles.service.AdoptantService;
import org.sebsy.bestioles.service.AnimalDto;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/moi")
public class MoiController {

    private final AdoptantService service;

    public MoiController(AdoptantService service) {
        this.service = service;
    }

    @GetMapping("/animaux")
    public List<AnimalDto> animaux(Authentication authentication) {
        return service.animauxDe(authentication.getName());
    }
}
