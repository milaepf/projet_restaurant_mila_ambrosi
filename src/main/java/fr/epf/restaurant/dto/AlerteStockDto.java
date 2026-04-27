package fr.epf.restaurant.dto;

public class AlerteStockDto {
    private Long ingredientId;
    private String nomIngredient;
    private double stockActuel;
    private double seuilAlerte;
    private double quantiteACommander;

    public AlerteStockDto(Long ingredientId, String nomIngredient, double stockActuel, double seuilAlerte,
            double quantiteACommander) {
        this.ingredientId = ingredientId;
        this.nomIngredient = nomIngredient;
        this.stockActuel = stockActuel;
        this.seuilAlerte = seuilAlerte;
        this.quantiteACommander = quantiteACommander;
    }

    public Long getIngredientId() {
        return ingredientId;
    }

    public void setIngredientId(Long ingredientId) {
        this.ingredientId = ingredientId;
    }

    public String getNomIngredient() {
        return nomIngredient;
    }

    public void setNomIngredient(String nomIngredient) {
        this.nomIngredient = nomIngredient;
    }

    public double getStockActuel() {
        return stockActuel;
    }

    public void setStockActuel(double stockActuel) {
        this.stockActuel = stockActuel;
    }

    public double getSeuilAlerte() {
        return seuilAlerte;
    }

    public void setSeuilAlerte(double seuilAlerte) {
        this.seuilAlerte = seuilAlerte;
    }

    public double getQuantiteACommander() {
        return quantiteACommander;
    }

    public void setQuantiteACommander(double quantiteACommander) {
        this.quantiteACommander = quantiteACommander;
    }
}