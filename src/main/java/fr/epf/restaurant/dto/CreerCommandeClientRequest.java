package fr.epf.restaurant.dto;

import java.util.List;

public class CreerCommandeClientRequest {
    private Long clientId;

    public static class LigneCommandeRequest {
        private Long platId;
        private int quantite;

        public Long getPlatId() {
            return platId;
        }

        public void setPlatId(Long platId) {
            this.platId = platId;
        }

        public int getQuantite() {
            return quantite;
        }

        public void setQuantite(int quantite) {
            this.quantite = quantite;
        }
    }

    private List<LigneCommandeRequest> lignes;

    public CreerCommandeClientRequest() {
    }

    public CreerCommandeClientRequest(Long clientId, List<LigneCommandeRequest> lignes) {
        this.clientId = clientId;
        this.lignes = lignes;
    }

    public Long getClientId() {
        return clientId;
    }

    public void setClientId(Long clientId) {
        this.clientId = clientId;
    }

    public List<LigneCommandeRequest> getLignes() {
        return lignes;
    }

    public void setLignes(List<LigneCommandeRequest> lignes) {
        this.lignes = lignes;
    }

}