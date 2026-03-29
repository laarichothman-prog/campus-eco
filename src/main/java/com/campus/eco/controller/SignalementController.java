package com.campus.eco.controller;

import com.campus.eco.model.Signalement;
import com.campus.eco.repository.SignalementRepository;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Controleur REST - expose les routes HTTP pour les signalements.
 *
 * Routes disponibles :
 *   GET    /api/signalements           → liste tous les signalements
 *   GET    /api/signalements/{id}      → un seul signalement par ID
 *   POST   /api/signalements           → creer un signalement
 *   PATCH  /api/signalements/{id}/statut → modifier le statut (US-03 Sprint 2)
 *
 * @CrossOrigin permet a index.html (port 8080) d'appeler l'API sans erreur CORS
 */
@RestController
@RequestMapping("/api/signalements")
@CrossOrigin(origins = "*")
public class SignalementController {

    private final SignalementRepository repository;

    // Injection par constructeur (recommande Spring)
    public SignalementController(SignalementRepository repository) {
        this.repository = repository;
    }

    // =========================================================
    // US-02 : GET /api/signalements
    // Retourne la liste complete, triee du plus recent au plus ancien
    // =========================================================
    @GetMapping
    public List<Signalement> getAll() {
        return repository.findAllByOrderByDateDesc();
    }

    // =========================================================
    // GET /api/signalements/{id}
    // Retourne un seul signalement (ou 404 si introuvable)
    // =========================================================
    @GetMapping("/{id}")
    public ResponseEntity<Signalement> getById(@PathVariable Long id) {
        return repository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // =========================================================
    // US-01 : POST /api/signalements
    // Corps JSON attendu : { "type": "...", "description": "..." }
    // Le statut et la date sont remplis automatiquement
    // =========================================================
    @PostMapping
    public ResponseEntity<?> create(@Valid @RequestBody Signalement signalement) {
        // Securite : on force le statut a "En cours" meme si le client envoie autre chose
        signalement.setStatut("En cours");

        Signalement saved = repository.save(signalement);
        return ResponseEntity.ok(saved);
    }

    // =========================================================
    // US-03 (Sprint 2) : PATCH /api/signalements/{id}/statut
    // Corps JSON attendu : { "statut": "Traité" }
    // Deja inclus ici pour que le projet soit complet
    // =========================================================
    @PatchMapping("/{id}/statut")
    public ResponseEntity<Signalement> updateStatut(
            @PathVariable Long id,
            @RequestBody java.util.Map<String, String> body) {

        String nouveauStatut = body.get("statut");

        // Validation : seuls ces 3 statuts sont acceptes
        if (!List.of("Nouveau", "En cours", "Traité").contains(nouveauStatut)) {
            return ResponseEntity.badRequest().build();
        }

        return repository.findById(id).map(s -> {
            s.setStatut(nouveauStatut);
            return ResponseEntity.ok(repository.save(s));
        }).orElse(ResponseEntity.notFound().build());
    }
}
