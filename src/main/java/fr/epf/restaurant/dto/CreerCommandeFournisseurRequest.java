package fr.epf.restaurant.dto;

import java.util.List;

public class CreerCommandeFournisseurRequest {
    private Long fournisseurId;
    private List<LigneCommandeRequest> lignes;

    public static class LigneCommandeRequest {
        private Long ingredientId;
        private int quantite;
        private double prixUnitaire;

        public Long getIngredientId() {
            return ingredientId;
        }
        public void setIngredientId(Long ingredientId) {
            this.ingredientId = ingredientId;
        }
        public int getQuantite() {
            return quantite;
        }
        public void setQuantite(int quantite) {
            this.quantite = quantite;
        }
        public double getPrixUnitaire() {
            return prixUnitaire;
        }
        public void setPrixUnitaire(double prixUnitaire) {
            this.prixUnitaire = prixUnitaire;
        }

    }

    public Long getFournisseurId() {
        return fournisseurId;
    }

    public void setFournisseurId(Long fournisseurId) {
        this.fournisseurId = fournisseurId;
    }

    public List<LigneCommandeRequest> getLignes() {
        return lignes;
    }

    public void setLignes(List<LigneCommandeRequest> lignes) {
        this.lignes = lignes;
    }

}