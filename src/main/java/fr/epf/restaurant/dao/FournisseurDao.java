package fr.epf.restaurant.dao;

import fr.epf.restaurant.model.Fournisseur;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Repository
public class FournisseurDao {
    private final JdbcTemplate jdbcTemplate;

    public FournisseurDao(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public List<Fournisseur> findAll() {
        return jdbcTemplate.query("SELECT * FROM FOURNISSEUR", new BeanPropertyRowMapper<>(Fournisseur.class));
    }

    public void save(Fournisseur fournisseur) {
        String sql = "INSERT INTO FOURNISSEUR (nom, contact, email) VALUES (?, ?, ?)";
        jdbcTemplate.update(sql, fournisseur.getNom(), fournisseur.getContact(), fournisseur.getEmail());
    }

    public List<Map<String, Object>> findCatalogueByFournisseur(Long fournisseurId) {
        String sql = """
                SELECT i.id, i.nom, i.unite, fi.prix_unitaire
                FROM INGREDIENT i
                JOIN FOURNISSEUR_INGREDIENT fi ON i.id = fi.ingredient_id
                WHERE fi.fournisseur_id = ?
                """;
        List<Map<String, Object>> rows = jdbcTemplate.queryForList(sql, fournisseurId);
        List<Map<String, Object>> catalogue = new ArrayList<>();
        for (Map<String, Object> row : rows) {
            Map<String, Object> item = new HashMap<>();
            item.put("ingredientId", row.get("ID"));
            item.put("ingredientNom", row.get("NOM"));
            item.put("ingredientUnite", row.get("UNITE"));
            item.put("prixUnitaire", row.get("PRIX_UNITAIRE"));
            catalogue.add(item);
        }
        return catalogue;
    }

}