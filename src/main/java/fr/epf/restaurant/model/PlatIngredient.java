package fr.epf.restaurant.model;

public class PlatIngredient {
    private Long platId;
    private Long ingredientId;
    private double quantiteRequise;

    public PlatIngredient(Long platId, Long ingredientId, double quantiteRequise) {
        this.platId = platId;
        this.ingredientId = ingredientId;
        this.quantiteRequise = quantiteRequise;
    }

    public Long getPlatId() {
        return platId;
    }

    public void setPlatId(Long platId) {
        this.platId = platId;
    }

    public Long getIngredientId() {
        return ingredientId;
    }

    public void setIngredientId(Long ingredientId) {
        this.ingredientId = ingredientId;
    }

    public double getQuantiteRequise() {
        return quantiteRequise;
    }

    public void setQuantiteRequise(double quantiteRequise) {
        this.quantiteRequise = quantiteRequise;
    }

}
