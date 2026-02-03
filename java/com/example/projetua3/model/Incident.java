package com.example.projetua3.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "Incidents")
public class Incident {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "IncidentId")
    private Long incidentId;

    @NotBlank
    @Size(min = 3, max = 200)
    @Column(name = "Titre", length = 200, nullable = false)
    private String titre;

    @Column(name = "Description", columnDefinition = "TEXT")
    private String description;

    @NotNull
    @Min(1)
    @Max(3)
    @Column(name = "Gravite", nullable = false)
    private Integer gravite;

    @NotNull
    @Min(1)
    @Max(3)
    @Column(name = "Statut", nullable = false)
    private Integer statut;

    @Column(name = "DateCreation", nullable = false, updatable = false)
    private LocalDateTime dateCreation;

    @PrePersist
    public void prePersist() {
        if (dateCreation == null) {
            dateCreation = LocalDateTime.now();
        }
    }

    public Long getIncidentId() { return incidentId; }
    public void setIncidentId(Long incidentId) { this.incidentId = incidentId; }
    public String getTitre() { return titre; }
    public void setTitre(String titre) { this.titre = titre; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public Integer getGravite() { return gravite; }
    public void setGravite(Integer gravite) { this.gravite = gravite; }
    public Integer getStatut() { return statut; }
    public void setStatut(Integer statut) { this.statut = statut; }
    public LocalDateTime getDateCreation() { return dateCreation; }
    public void setDateCreation(LocalDateTime dateCreation) { this.dateCreation = dateCreation; }

    @Transient
    public String getGraviteLabel() {
        if (gravite == null) return "";
        return switch (gravite) {
            case 1 -> "Mineur";
            case 2 -> "Majeur";
            case 3 -> "Critique";
            default -> "";
        };
    }

    @Transient
    public String getStatutLabel() {
        if (statut == null) return "";
        return switch (statut) {
            case 1 -> "Ouvert";
            case 2 -> "En cours";
            case 3 -> "Résolu";
            default -> "";
        };
    }
}
