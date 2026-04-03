package com.example.demo.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.util.Date;

@Document(collection = "sinistres")
public class Sinistre {

    @Id
    private String id;

    private String titre;        // titre du sinistre
    private String description;  // description du sinistre
    private Date date;           // date du sinistre
    private String statut;       // EN_ATTENTE, VALIDÉ, REFUSÉ
    private String commentaire;  // commentaire du gestionnaire
    private String userId;       // id de l’utilisateur qui a créé le sinistre

    // ----- Constructeurs -----
    public Sinistre() {}

    public Sinistre(String titre, String description, Date date, String userId) {
        this.titre = titre;
        this.description = description;
        this.date = date;
        this.userId = userId;
        this.statut = "EN_ATTENTE";
        this.commentaire = "";
    }

    // ----- Getters et Setters -----
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getTitre() { return titre; }
    public void setTitre(String titre) { this.titre = titre; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public Date getDate() { return date; }
    public void setDate(Date date) { this.date = date; }

    public String getStatut() { return statut; }
    public void setStatut(String statut) { this.statut = statut; }

    public String getCommentaire() { return commentaire; }
    public void setCommentaire(String commentaire) { this.commentaire = commentaire; }

    public String getUserId() { return userId; }
    public void setUserId(String userId) { this.userId = userId; }
}