package org.sebsy.bestioles.web;

import jakarta.validation.Valid;
import java.net.URI;
import java.util.List;
import org.sebsy.bestioles.service.AnimalDto;
import org.sebsy.bestioles.service.AnimalForm;
import org.sebsy.bestioles.service.AnimalService;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

@RestController
@RequestMapping("/api/animaux")
public class AnimalController {

    private final AnimalService service;

    public AnimalController(AnimalService service) {
        this.service = service;
    }

    @GetMapping
    public List<AnimalDto> lister() {
        return service.lister(Pageable.unpaged(Sort.by("name"))).getContent();
    }

    @GetMapping("/{id}")
    public AnimalDto trouver(@PathVariable Integer id) {
        return service.trouver(id);
    }

    @PostMapping
    public ResponseEntity<AnimalDto> creer(@Valid @RequestBody AnimalForm form) {
        AnimalDto cree = service.creer(form);
        URI location = ServletUriComponentsBuilder.fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(cree.id())
                .toUri();
        return ResponseEntity.created(location).body(cree);
    }

    @PutMapping("/{id}")
    public AnimalDto modifier(@PathVariable Integer id, @Valid @RequestBody AnimalForm form) {
        return service.modifier(id, form);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> supprimer(@PathVariable Integer id) {
        service.supprimer(id);
        return ResponseEntity.noContent().build();
    }
}
