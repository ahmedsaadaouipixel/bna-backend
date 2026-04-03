package com.example.demo.service;

import com.example.demo.model.Sinistre;
import com.example.demo.repository.SinistreRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;
import java.util.Optional;

@Service
public class SinistreService {

    @Autowired
    private SinistreRepository repository;

    // ================= USER =================

    // 🔹 Créer un sinistre
    public Sinistre create(Sinistre s) {
        s.setDate(new Date());              // date automatique
        s.setStatut("EN_ATTENTE");          // statut automatique
        return repository.save(s);
    }

    // 🔹 Récupérer MES sinistres (par userId)
    public List<Sinistre> getByUser(String userId) {
        return repository.findByUserId(userId);
    }

    // ================= GESTIONNAIRE =================

    // 🔹 Récupérer TOUS les sinistres
    public List<Sinistre> getAll() {
        return repository.findAll();
    }

    // 🔹 Récupérer un sinistre par ID
    public Sinistre getSinistreById(String id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Sinistre non trouvé avec l'id : " + id));
    }

    // 🔹 Modifier statut + commentaire
    public Sinistre updateStatus(String id, String statut, String commentaire) {
        Sinistre s = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Sinistre non trouvé"));

        s.setStatut(statut);
        s.setCommentaire(commentaire);

        return repository.save(s);
    }

    // 🔹 Mettre à jour titre, description, date (optionnel)
    public Sinistre updateSinistre(String id, Sinistre sDetails) {
        Sinistre s = getSinistreById(id);
        if (sDetails.getTitre() != null) s.setTitre(sDetails.getTitre());
        if (sDetails.getDescription() != null) s.setDescription(sDetails.getDescription());
        if (sDetails.getDate() != null) s.setDate(sDetails.getDate());
        return repository.save(s);
    }

    // 🔹 Supprimer un sinistre
    public void deleteSinistre(String id) {
        Sinistre s = getSinistreById(id);
        repository.delete(s);
    }
}