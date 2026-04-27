package fr.epf.restaurant.dao;

import fr.epf.restaurant.model.Plat;
import fr.epf.restaurant.model.PlatIngredient;

import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Repository
public class PlatDao {
    private final JdbcTemplate jdbcTemplate;

    public PlatDao(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public List<Plat> findAll() {
        return jdbcTemplate.query("SELECT * FROM PLAT", new BeanPropertyRowMapper<>(Plat.class));
    }

    public Plat findById(Long id) {
        return jdbcTemplate.queryForObject("SELECT * FROM PLAT WHERE id = ?",
                new BeanPropertyRowMapper<>(Plat.class), id);
    }

    public void save(Plat plat) {
        String sql = "INSERT INTO PLAT (nom, description, prix) VALUES (?, ?, ?)";
        jdbcTemplate.update(sql, plat.getNom(), plat.getDescription(), plat.getPrix());
    }


    public List<IngredientBesoin> findIngredientsForPlat(Long platId) {
        String sql = "SELECT i.id, i.nom, i.stock_actuel, pi.quantite_requise " +
                     "FROM INGREDIENT i " +
                     "JOIN PLAT_INGREDIENT pi ON i.id = pi.ingredient_id " +
                     "WHERE pi.plat_id = ?";
        return jdbcTemplate.query(sql, new BeanPropertyRowMapper<>(IngredientBesoin.class), platId);
    }

    public static class IngredientBesoin {
        private Long id;
        private String nom;
        private double stockActuel;
        private double quantiteRequise;

        public Long getId() {
            return id;
        }
        public void setId(Long id) {
            this.id = id;
        }
        public String getNom() {
            return nom;
        }
        public void setNom(String nom) {
            this.nom = nom;
        }
        public double getStockActuel() {
            return stockActuel;
        }
        public void setStockActuel(double stockActuel) {
            this.stockActuel = stockActuel;
        }
        public double getQuantiteRequise() {
            return quantiteRequise;
        }
        public void setQuantiteRequise(double quantiteRequise) {
            this.quantiteRequise = quantiteRequise;
        }

    }

    public List<PlatIngredient> findIngredientsByPlatId(Long platId) {
        String sql = "SELECT * FROM PLAT_INGREDIENT WHERE plat_id = ?";
        return jdbcTemplate.query(sql, new BeanPropertyRowMapper<>(PlatIngredient.class), platId);
    }

    public Map<String, Object> findDetailsById(Long id) {
        String sqlPlat = "SELECT id, nom, description, prix FROM PLAT WHERE id = ?";
        List<Map<String, Object>> platRows = jdbcTemplate.queryForList(sqlPlat, id);
        if (platRows.isEmpty()) {
            return null;
        }
        Map<String, Object> row = platRows.get(0);
        Map<String, Object> plat = new HashMap<>();
        plat.put("id", row.get("ID"));
        plat.put("nom", row.get("NOM"));
        plat.put("description", row.get("DESCRIPTION"));
        plat.put("prix", row.get("PRIX"));
        String sqlIngredients = """
            SELECT i.nom, i.unite, pi.quantite_requise
            FROM PLAT_INGREDIENT pi
            JOIN INGREDIENT i ON pi.ingredient_id = i.id
            WHERE pi.plat_id = ?
        """;
        List<Map<String, Object>> rawLignes = jdbcTemplate.queryForList(sqlIngredients, id);
        List<Map<String, Object>> ingredientsPourFrontend = new ArrayList<>();
        for (Map<String, Object> rl : rawLignes) {
            Map<String, Object> ligneTableau = new HashMap<>();
            Map<String, Object> ingredientDetails = new HashMap<>();
            ingredientDetails.put("nom", rl.get("NOM"));
            ingredientDetails.put("unite", rl.get("UNITE"));
            ligneTableau.put("ingredient", ingredientDetails); // On imbrique l'ingrédient
            ligneTableau.put("quantiteRequise", rl.get("QUANTITE_REQUISE")); // On met la quantité à côté
            ingredientsPourFrontend.add(ligneTableau);
        }
        plat.put("ingredients", ingredientsPourFrontend);
        return plat;
    }
}