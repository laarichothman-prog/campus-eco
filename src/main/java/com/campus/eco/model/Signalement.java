package com.campus.eco.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import java.time.LocalDateTime;

/**
 * Entite JPA qui represente un signalement ecologique.
 * Correspond directement a la table "signalements" en base de donnees.
 */
@Entity
@Table(name = "signalements")
public class Signalement {

    // ---- Champs ----

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Le type est obligatoire")
    @Column(nullable = false, length = 100)
    private String type;

    @NotBlank(message = "La description est obligatoire")
    @Column(nullable = false, columnDefinition = "TEXT")
    private String description;

    @Column(nullable = false, length = 50)
    private String statut = "En cours";   // valeur par defaut

    @Column(nullable = false)
    private LocalDateTime date = LocalDateTime.now();   // auto-rempli

    // ---- Constructeurs ----

    public Signalement() {}

    public Signalement(String type, String description) {
        this.type        = type;
        this.description = description;
    }

    // ---- Getters & Setters ----

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getType() { return type; }
    public void setType(String type) { this.type = type; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public String getStatut() { return statut; }
    public void setStatut(String statut) { this.statut = statut; }

    public LocalDateTime getDate() { return date; }
    public void setDate(LocalDateTime date) { this.date = date; }

    @Override
    public String toString() {
        return "Signalement{id=" + id + ", type='" + type + "', statut='" + statut + "'}";
    }
}
