package fr.epf.restaurant.dao;

import fr.epf.restaurant.model.CommandeFournisseur;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;
import org.springframework.stereotype.Repository;
import java.sql.PreparedStatement;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Repository
public class CommandeFournisseurDao {
    private final JdbcTemplate jdbcTemplate;

    public CommandeFournisseurDao(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public List<Map<String, Object>> findAll() {
        String sql = """
                SELECT c.id, c.date_commande, c.statut,
                    f.id AS f_id, f.nom AS f_nom, f.contact AS f_contact, f.email AS f_email
                FROM COMMANDE_FOURNISSEUR c
                JOIN FOURNISSEUR f ON c.fournisseur_id = f.id
                ORDER BY c.date_commande DESC
                """;
        List<Map<String, Object>> rows = jdbcTemplate.queryForList(sql);
        List<Map<String, Object>> commandes = new ArrayList<>();
        for (Map<String, Object> row : rows) {
            Map<String, Object> commande = new HashMap<>();
            Long commandeId = ((Number) row.get("ID")).longValue();
            commande.put("id", commandeId);
            commande.put("dateCommande", row.get("DATE_COMMANDE"));
            commande.put("statut", row.get("STATUT"));
            Map<String, Object> fournisseurObj = new HashMap<>();
            fournisseurObj.put("id", row.get("F_ID"));
            fournisseurObj.put("nom", row.get("F_NOM"));
            fournisseurObj.put("contact", row.get("F_CONTACT"));
            fournisseurObj.put("email", row.get("F_EMAIL"));
            commande.put("fournisseur", fournisseurObj);
            String sqlLignes = """
                    SELECT l.id AS ligne_id, l.quantite_commandee, l.prix_unitaire,
                        i.id AS ing_id, i.nom AS ing_nom, i.unite AS ing_unite,
                        i.stock_actuel, i.seuil_alerte
                    FROM LIGNE_COMMANDE_FOURNISSEUR l
                    JOIN INGREDIENT i ON l.ingredient_id = i.id
                    WHERE l.commande_fournisseur_id = ?
                    """;
            List<Map<String, Object>> rowsLignes = jdbcTemplate.queryForList(sqlLignes, commandeId);
            List<Map<String, Object>> lignesFormatted = new ArrayList<>();
            for (Map<String, Object> rl : rowsLignes) {
                Map<String, Object> ligne = new HashMap<>();
                ligne.put("id", rl.get("LIGNE_ID"));
                ligne.put("quantiteCommandee", rl.get("QUANTITE_COMMANDEE"));
                ligne.put("prixUnitaire", rl.get("PRIX_UNITAIRE"));
                Map<String, Object> ingObj = new HashMap<>();
                ingObj.put("id", rl.get("ING_ID"));
                ingObj.put("nom", rl.get("ING_NOM"));
                ingObj.put("unite", rl.get("ING_UNITE"));
                ingObj.put("stockActuel", rl.get("STOCK_ACTUEL"));
                ingObj.put("seuilAlerte", rl.get("SEUIL_ALERTE"));
                ligne.put("ingredient", ingObj);
                lignesFormatted.add(ligne);
            }
            commande.put("lignes", lignesFormatted);
            commandes.add(commande);
        }
        return commandes;
    }

    public CommandeFournisseur findById(Long id) {
        return jdbcTemplate.queryForObject("SELECT * FROM COMMANDE_FOURNISSEUR WHERE id = ?",
                new BeanPropertyRowMapper<>(CommandeFournisseur.class), id);
    }

    public void delete(Long id) {
        jdbcTemplate.update("DELETE FROM LIGNE_COMMANDE_FOURNISSEUR WHERE commande_fournisseur_id = ?", id);
        jdbcTemplate.update("DELETE FROM COMMANDE_FOURNISSEUR WHERE id = ?", id);
    }

   public Map<String, Object> findDetailsById(Long id) {
        String sql = """
                SELECT c.id, c.date_commande, c.statut,
                    f.id AS f_id, f.nom AS f_nom, f.contact AS f_contact, f.email AS f_email
                FROM COMMANDE_FOURNISSEUR c
                JOIN FOURNISSEUR f ON c.fournisseur_id = f.id
                WHERE c.id = ?
                """;
        List<Map<String, Object>> rows = jdbcTemplate.queryForList(sql, id);
        if (rows.isEmpty()) {
            return null;
        }
        Map<String, Object> row = rows.get(0);
        Map<String, Object> commande = new HashMap<>();
        commande.put("id", row.get("ID"));
        commande.put("dateCommande", row.get("DATE_COMMANDE"));
        commande.put("statut", row.get("STATUT"));
        Map<String, Object> fournisseurObj = new HashMap<>();
        fournisseurObj.put("id", row.get("F_ID"));
        fournisseurObj.put("nom", row.get("F_NOM"));
        fournisseurObj.put("contact", row.get("F_CONTACT"));
        fournisseurObj.put("email", row.get("F_EMAIL"));
        commande.put("fournisseur", fournisseurObj);
        String sqlLignes = """
                SELECT l.id AS ligne_id, l.quantite_commandee, l.prix_unitaire,
                    i.id AS ing_id, i.nom AS ing_nom, i.unite AS ing_unite,
                    i.stock_actuel, i.seuil_alerte
                FROM LIGNE_COMMANDE_FOURNISSEUR l
                JOIN INGREDIENT i ON l.ingredient_id = i.id
                WHERE l.commande_fournisseur_id = ?
                """;
        List<Map<String, Object>> rowsLignes = jdbcTemplate.queryForList(sqlLignes, id);
        List<Map<String, Object>> lignesFormatted = new ArrayList<>();
        for (Map<String, Object> rl : rowsLignes) {
            Map<String, Object> ligne = new HashMap<>();
            ligne.put("id", rl.get("LIGNE_ID"));
            ligne.put("quantiteCommandee", rl.get("QUANTITE_COMMANDEE"));
            ligne.put("prixUnitaire", rl.get("PRIX_UNITAIRE"));
            Map<String, Object> ingObj = new HashMap<>();
            ingObj.put("id", rl.get("ING_ID"));
            ingObj.put("nom", rl.get("ING_NOM"));
            ingObj.put("unite", rl.get("ING_UNITE"));
            ingObj.put("stockActuel", rl.get("STOCK_ACTUEL"));
            ingObj.put("seuilAlerte", rl.get("SEUIL_ALERTE"));
            ligne.put("ingredient", ingObj);
            lignesFormatted.add(ligne);
        }
        commande.put("lignes", lignesFormatted);
        return commande;
    }

   public Long save(Long fournisseurId, String statut) {
        String sql = """
            INSERT INTO COMMANDE_FOURNISSEUR (fournisseur_id, date_commande, statut)
            VALUES (?, CURRENT_TIMESTAMP, ?)
        """;
        KeyHolder keyHolder = new GeneratedKeyHolder();
        jdbcTemplate.update(connection -> {
            PreparedStatement ps = connection.prepareStatement(sql, new String[] {"ID"});
            ps.setLong(1, fournisseurId);
            ps.setString(2, statut);
            return ps;
        }, keyHolder);
        Map<String, Object> keys = keyHolder.getKeys();
        if (keys != null && keys.containsKey("ID")) {
            return ((Number) keys.get("ID")).longValue();
        }
        return ((Number) keys.get("id")).longValue();
    }

    public void saveLigne(Long commandeId, Long ingredientId, int quantite, double prix) {
        String sql = """
        INSERT INTO LIGNE_COMMANDE_FOURNISSEUR
        (commande_fournisseur_id, ingredient_id, quantite_commandee, prix_unitaire)
        VALUES (?, ?, ?, ?)
        """;
        jdbcTemplate.update(sql, commandeId, ingredientId, quantite, prix);
    }

    public void updateStatut(Long id, String statut) {
        jdbcTemplate.update("UPDATE COMMANDE_FOURNISSEUR SET statut = ? WHERE id = ?", statut, id);
    }

    public List<Map<String, Object>> findLignesByCommandeId(Long commandeId) {
        String sql = """
            SELECT ingredient_id, quantite_commandee
            FROM LIGNE_COMMANDE_FOURNISSEUR
            WHERE commande_fournisseur_id = ?
            """;
        return jdbcTemplate.queryForList(sql, commandeId);
    }

    public void ajouterStock(Long ingredientId, int quantite) {
        String sql = "UPDATE INGREDIENT SET stock_actuel = stock_actuel + ? WHERE id = ?";
        jdbcTemplate.update(sql, quantite, ingredientId);
    }

    public void deleteLignesByCommandeId(Long id) {
        jdbcTemplate.update("DELETE FROM LIGNE_COMMANDE_FOURNISSEUR WHERE commande_fournisseur_id = ?", id);
    }

    public void deleteCommandeById(Long id) {
        jdbcTemplate.update("DELETE FROM COMMANDE_FOURNISSEUR WHERE id = ?", id);
    }

}