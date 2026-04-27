package fr.epf.restaurant.dto;

import java.util.List;
import fr.epf.restaurant.model.Commande;

public class PreparationResultDto {
    private Commande commande;
    private List<AlerteStockDto> alertes;

    public PreparationResultDto() {
    }

    public PreparationResultDto(Commande commande, List<AlerteStockDto> alertes) {
        this.commande = commande;
        this.alertes = alertes;
    }

    public Commande getCommande() {
        return commande;
    }

    public void setCommande(Commande commande) {
        this.commande = commande;
    }

    public List<AlerteStockDto> getAlertes() {
        return alertes;
    }

    public void setAlerts(List<AlerteStockDto> alertes) {
        this.alertes = alertes;
    }
}