package com.example.demo.controller;

import com.example.demo.model.Sinistre;
import com.example.demo.service.SinistreService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/sinistres")
@CrossOrigin(origins = "http://localhost:4200") // Angular
public class SinistreController {

    @Autowired
    private SinistreService sinistreService;

    // ================= USER =================

    // 🔹 Créer un sinistre (ROLE_USER)
    @PostMapping
    public Sinistre createSinistre(@RequestBody Sinistre sinistre, Authentication authentication) {
        String userId = authentication.getName(); // récupéré depuis token JWT
        sinistre.setUserId(userId);               // forcer le userId du sinistre
        return sinistreService.create(sinistre);
    }

    // 🔹 Récupérer MES sinistres (ROLE_USER)
    @GetMapping("/user")
    public List<Sinistre> getUserSinistres(Authentication authentication) {
        String userId = authentication.getName(); // récupéré depuis token JWT
        return sinistreService.getByUser(userId);
    }

    // ================= GESTIONNAIRE =================

    // 🔹 Récupérer TOUS les sinistres (ROLE_GESTIONNAIRE)
    @PreAuthorize("hasRole('GESTIONNAIRE')")
    @GetMapping
    public List<Sinistre> getAllSinistres() {
        return sinistreService.getAll();
    }

    // 🔹 Modifier statut + commentaire (ROLE_GESTIONNAIRE)
    @PreAuthorize("hasRole('GESTIONNAIRE')")
    @PutMapping("/{id}")
    public Sinistre updateStatus(@PathVariable String id, @RequestBody Sinistre sinistre) {
        return sinistreService.updateStatus(
                id,
                sinistre.getStatut(),
                sinistre.getCommentaire()
        );
    }

    // 🔹 Supprimer un sinistre (ROLE_GESTIONNAIRE)
    @PreAuthorize("hasRole('GESTIONNAIRE')")
    @DeleteMapping("/{id}")
    public void deleteSinistre(@PathVariable String id) {
        sinistreService.deleteSinistre(id);
    }

    // ================= GET sinistre par ID (optionnel)
    @PreAuthorize("hasRole('GESTIONNAIRE') or hasRole('USER')")
    @GetMapping("/{id}")
    public Sinistre getSinistreById(@PathVariable String id) {
        return sinistreService.getSinistreById(id);
    }
}