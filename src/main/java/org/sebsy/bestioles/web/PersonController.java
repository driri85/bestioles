package org.sebsy.bestioles.web;

import jakarta.validation.Valid;
import org.sebsy.bestioles.service.PersonDto;
import org.sebsy.bestioles.service.PersonForm;
import org.sebsy.bestioles.service.PersonService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/personnes")
public class PersonController {

    private final PersonService service;

    public PersonController(PersonService service) {
        this.service = service;
    }

    @GetMapping("/{id}")
    public PersonDto trouver(@PathVariable Integer id) {
        return service.trouver(id);
    }

    @PutMapping("/{id}")
    public PersonDto modifier(@PathVariable Integer id, @Valid @RequestBody PersonForm form) {
        return service.modifier(id, form);
    }
}
