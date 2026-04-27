package fr.epf.restaurant.model;

import java.time.LocalDateTime;

public class CommandeClient {
    private Long id;
    private Long clientId;
    private LocalDateTime dateCommande;
    private String statut;

    public CommandeClient() {
    }

    public CommandeClient(Long id, Long clientId, LocalDateTime dateCommande, String statut) {
        this.id = id;
        this.clientId = clientId;
        this.dateCommande = dateCommande;
        this.statut = statut;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getClientId() {
        return clientId;
    }

    public void setClientId(Long clientId) {
        this.clientId = clientId;
    }

    public LocalDateTime getDateCommande() {
        return dateCommande;
    }

    public void setDateCommande(LocalDateTime dateCommande) {
        this.dateCommande = dateCommande;
    }

    public String getStatut() {
        return statut;
    }

    public void setStatut(String statut) {
        this.statut = statut;
    }
}