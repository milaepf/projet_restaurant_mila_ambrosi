package fr.epf.restaurant.dao;

import fr.epf.restaurant.model.Ingredient;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

@Repository
public class IngredientDao {
    private final JdbcTemplate jdbcTemplate;

    public IngredientDao(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public List<Ingredient> findAll() {
        String sql = "SELECT * FROM INGREDIENT";
        return jdbcTemplate.query(sql, new BeanPropertyRowMapper<>(Ingredient.class));
    }

    public Ingredient findById(Long id) {
        return jdbcTemplate.queryForObject("SELECT * FROM INGREDIENT WHERE id = ?",
                new BeanPropertyRowMapper<>(Ingredient.class), id);
    }

    public void save(Ingredient ingredient) {
        String sql = "INSERT INTO INGREDIENT (nom, unite, stock_actuel, seuil_alerte) VALUES (?, ?, ?, ?)";
        jdbcTemplate.update(sql, ingredient.getNom(), ingredient.getUnite(), ingredient.getStockActuel(),
                ingredient.getSeuilAlerte());
    }

    public List<Ingredient> findIngredientsSousAlerte() {
        return jdbcTemplate.query("SELECT * FROM INGREDIENT WHERE stock_actuel < seuil_alerte",
                new BeanPropertyRowMapper<>(Ingredient.class));
    }

    public void updateStock(Long id, double nouveauStock) {
        jdbcTemplate.update("UPDATE INGREDIENT SET stock_actuel = ? WHERE id = ?",
                nouveauStock, id);
    }


    public Map<String, Object> findRawById(Long id) {
        String sql = "SELECT id, stock_actuel, seuil_alerte FROM INGREDIENT WHERE id = ?";
        return jdbcTemplate.queryForMap(sql, id);
    }

    public Map<String, Object> findMeilleurFournisseur(Long ingredientId) {
        String sql = "SELECT f.id, f.nom, fi.prix_unitaire " +
                    "FROM FOURNISSEUR f " +
                    "JOIN FOURNISSEUR_INGREDIENT fi ON f.id = fi.fournisseur_id " +
                    "WHERE fi.ingredient_id = ? " +
                    "ORDER BY fi.prix_unitaire ASC LIMIT 1";
        List<Map<String, Object>> rows = jdbcTemplate.queryForList(sql, ingredientId);
        return rows.isEmpty() ? null : rows.get(0);
    }

    public List<Map<String, Object>> findPrixParFournisseur(Long ingredientId) {
        String sql = "SELECT f.id, f.nom, fi.prix_unitaire " +
                    "FROM FOURNISSEUR f " +
                    "JOIN FOURNISSEUR_INGREDIENT fi ON f.id = fi.fournisseur_id " +
                    "WHERE fi.ingredient_id = ?";
        List<Map<String, Object>> rows = jdbcTemplate.queryForList(sql, ingredientId);
        List<Map<String, Object>> resultats = new ArrayList<>();
        for (Map<String, Object> row : rows) {
            Map<String, Object> map = new HashMap<>();
            map.put("fournisseurId", row.get("ID"));
            map.put("fournisseurNom", row.get("NOM"));
            map.put("prixUnitaire", row.get("PRIX_UNITAIRE"));
            resultats.add(map);
        }
        return resultats;
    }
}