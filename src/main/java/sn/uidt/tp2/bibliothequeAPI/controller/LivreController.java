package sn.uidt.tp2.bibliothequeAPI.controller;

import java.net.URI;
import java.util.List;

import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import sn.uidt.tp2.bibliothequeAPI.model.Livre;
import sn.uidt.tp2.bibliothequeAPI.service.LivreService;

@RestController
@RequestMapping("/api/livres")
public class LivreController {

    private final LivreService livreService;

    public LivreController(LivreService livreService) {
        this.livreService = livreService;
    }

    @GetMapping
    public ResponseEntity<List<Livre>> getAllLivres() {
        return ResponseEntity.ok(livreService.findAll());
    }

    @GetMapping("/recherche")
    public ResponseEntity<List<Livre>> searchLivres(
            @RequestParam(required = false) String titre,
            @RequestParam(required = false) String auteur
    ) {
        return ResponseEntity.ok(livreService.search(titre, auteur));
    }

    @GetMapping("/{id}")
    public ResponseEntity<Livre> getLivreById(@PathVariable Long id) {
        return livreService.findById(id)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Livre> createLivre(@Valid @RequestBody Livre livre) {
        livre.setId(null);
        Livre savedLivre = livreService.save(livre);
        URI location = ServletUriComponentsBuilder.fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(savedLivre.getId())
                .toUri();

        return ResponseEntity.created(location).body(savedLivre);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Livre> updateLivre(@PathVariable Long id, @Valid @RequestBody Livre livre) {
        if (livreService.findById(id).isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        livre.setId(id);
        Livre updatedLivre = livreService.save(livre);
        return ResponseEntity.ok(updatedLivre);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteLivre(@PathVariable Long id) {
        if (livreService.findById(id).isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        livreService.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
