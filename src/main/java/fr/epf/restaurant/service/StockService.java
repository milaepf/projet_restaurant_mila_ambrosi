package fr.epf.restaurant.service;

import fr.epf.restaurant.dao.IngredientDao;
import fr.epf.restaurant.model.Ingredient;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class StockService {
    private final IngredientDao ingredientDao;

    public StockService(IngredientDao ingredientDao) {
        this.ingredientDao = ingredientDao;
    }

    public void modifierStock(Long ingredientId, double quantite) {
        Ingredient ingredient = ingredientDao.findById(ingredientId);
        double nouveauStock = ingredient.getStockActuel() + quantite;
        ingredientDao.updateStock(ingredientId, nouveauStock);
    }

    public List<Ingredient> verifierAlertes() {
        return ingredientDao.findIngredientsSousAlerte();
    }
}