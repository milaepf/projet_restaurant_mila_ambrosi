package fr.epf.restaurant.model;

public class LigneCommandeFournisseur {
    private Long id;
    private Long commandeFournisseurId;
    private Long ingredientId;
    private double quantiteCommandee;
    private double prixUnitaire;

    public LigneCommandeFournisseur(Long id, Long commandeFournisseurId, Long ingredientId, double quantiteCommandee,
            double prixUnitaire) {
        this.id = id;
        this.commandeFournisseurId = commandeFournisseurId;
        this.ingredientId = ingredientId;
        this.quantiteCommandee = quantiteCommandee;
        this.prixUnitaire = prixUnitaire;
    }

    public Long getId() {
        return id;
    }
    public void setId(Long id) {
        this.id = id;
    }
    public Long getCommandeFournisseurId() {
        return commandeFournisseurId;
    }
    public void setCommandeFournisseurId(Long commandeFournisseurId) {
        this.commandeFournisseurId = commandeFournisseurId;
    }
    public Long getIngredientId() {
        return ingredientId;
    }
    public void setIngredientId(Long ingredientId) {
        this.ingredientId = ingredientId;
    }
    public double getQuantiteCommandee() {
        return quantiteCommandee;
    }
    public void setQuantiteCommandee(double quantiteCommandee) {
        this.quantiteCommandee = quantiteCommandee;
    }
    public double getPrixUnitaire() {
        return prixUnitaire;
    }
    public void setPrixUnitaire(double prixUnitaire) {
        this.prixUnitaire = prixUnitaire;
    }

}
