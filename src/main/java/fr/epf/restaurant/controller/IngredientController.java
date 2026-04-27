package fr.epf.restaurant.controller;

import fr.epf.restaurant.dao.IngredientDao;
import fr.epf.restaurant.dto.RecommandationDto;
import fr.epf.restaurant.model.Ingredient;

import java.util.List;
import java.util.Map;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/ingredients")
public class IngredientController {

    private final IngredientDao ingredientDao;

    public IngredientController(IngredientDao ingredientDao) {
        this.ingredientDao = ingredientDao;
    }

    @GetMapping
    public List<Ingredient> getAllIngredients() {
        return ingredientDao.findAll();
    }

    @PostMapping
    public void createIngredient(@RequestBody Ingredient ingredient) {
        ingredientDao.save(ingredient);
    }

    @GetMapping("/alertes")
    public List<Ingredient> getAlertes() {
        return ingredientDao.findIngredientsSousAlerte();
    }

   @GetMapping("/{id}/recommandation")
    public RecommandationDto getRecommandation(@PathVariable Long id) {
        Map<String, Object> ing = ingredientDao.findRawById(id);
        double stock = ((Number) ing.get("STOCK_ACTUEL")).doubleValue();
        double seuil = ((Number) ing.get("SEUIL_ALERTE")).doubleValue();
        double quantite = (stock < seuil) ? 2 * (seuil - stock) : seuil;
        Map<String, Object> f = ingredientDao.findMeilleurFournisseur(id);
        RecommandationDto dto = new RecommandationDto(id, null, seuil, quantite);
        dto.setQuantiteRecommandee(quantite);
        if (f != null) {
            dto.setFournisseurId(((Number) f.get("ID")).longValue());
            dto.setFournisseurNom((String) f.get("NOM"));
            dto.setPrixUnitaire(((Number) f.get("PRIX_UNITAIRE")).doubleValue());
        } else {
            dto.setFournisseurNom("Non trouvé");
        }
        return dto;
    }

    @GetMapping("/{id}/prix")
    public List<Map<String, Object>> getPrixParFournisseur(@PathVariable Long id) {
        return ingredientDao.findPrixParFournisseur(id);
    }

}
