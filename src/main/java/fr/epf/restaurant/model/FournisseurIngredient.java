package fr.epf.restaurant.model;

public class FournisseurIngredient {
    private Long fournisseurId;
    private Long ingredientId;
    private double prixUnitaire;

    public FournisseurIngredient() {}

    public FournisseurIngredient(Long fournisseurId, Long ingredientId, double prixUnitaire) {
        this.fournisseurId = fournisseurId;
        this.ingredientId = ingredientId;
        this.prixUnitaire = prixUnitaire;
    }

    public Long getFournisseurId() {
        return fournisseurId;
    }

    public void setFournisseurId(Long fournisseurId) {
        this.fournisseurId = fournisseurId;
    }

    public Long getIngredientId() {
        return ingredientId;
    }

    public void setIngredientId(Long ingredientId) {
        this.ingredientId = ingredientId;
    }

    public double getPrixUnitaire() {
        return prixUnitaire;
    }

    public void setPrixUnitaire(double prixUnitaire) {
        this.prixUnitaire = prixUnitaire;
    }

}