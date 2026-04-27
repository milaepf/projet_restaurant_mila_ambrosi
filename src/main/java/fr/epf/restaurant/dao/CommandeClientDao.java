package fr.epf.restaurant.dao;

import fr.epf.restaurant.model.CommandeClient;
import fr.epf.restaurant.model.LigneCommandeClient;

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
public class CommandeClientDao {
    private final JdbcTemplate jdbcTemplate;

    public CommandeClientDao(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

   public List<Map<String, Object>> findAll() {
    String sql = """
            SELECT c.id, c.date_commande, c.statut,
                   cl.id AS client_id, cl.nom AS client_nom, cl.prenom AS client_prenom,
                   cl.email AS client_email, cl.telephone AS client_tel
            FROM COMMANDE_CLIENT c
            JOIN CLIENT cl ON c.client_id = cl.id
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
        Map<String, Object> clientObj = new HashMap<>();
        clientObj.put("id", row.get("CLIENT_ID"));
        clientObj.put("nom", row.get("CLIENT_NOM"));
        clientObj.put("prenom", row.get("CLIENT_PRENOM"));
        clientObj.put("email", row.get("CLIENT_EMAIL"));
        clientObj.put("telephone", row.get("CLIENT_TEL"));
        commande.put("client", clientObj);
        String sqlLignes = """
                SELECT lc.id AS ligne_id, lc.quantite,
                       p.id AS plat_id, p.nom AS plat_nom,
                       p.description AS plat_desc, p.prix AS plat_prix
                FROM LIGNE_COMMANDE_CLIENT lc
                JOIN PLAT p ON lc.plat_id = p.id
                WHERE lc.commande_client_id = ?
                """;
        List<Map<String, Object>> rowsLignes = jdbcTemplate.queryForList(sqlLignes, commandeId);
        List<Map<String, Object>> lignesFormatted = new ArrayList<>();
        for (Map<String, Object> rl : rowsLignes) {
            Map<String, Object> ligne = new HashMap<>();
            ligne.put("id", rl.get("LIGNE_ID"));
            ligne.put("quantite", rl.get("QUANTITE"));
            Map<String, Object> platObj = new HashMap<>();
            platObj.put("id", rl.get("PLAT_ID"));
            platObj.put("nom", rl.get("PLAT_NOM"));
            platObj.put("description", rl.get("PLAT_DESC"));
            platObj.put("prix", rl.get("PLAT_PRIX"));
            ligne.put("plat", platObj);
            lignesFormatted.add(ligne);
        }
        commande.put("lignes", lignesFormatted);
        commandes.add(commande);
    }
        return commandes;
    }

    public CommandeClient findById(Long id) {
        return jdbcTemplate.queryForObject("SELECT * FROM COMMANDE_CLIENT WHERE id = ?",
                new BeanPropertyRowMapper<>(CommandeClient.class), id);
    }

    public void delete(Long id) {
        jdbcTemplate.update("DELETE FROM LIGNE_COMMANDE_CLIENT WHERE commande_client_id = ?", id);
        jdbcTemplate.update("DELETE FROM COMMANDE_CLIENT WHERE id = ?", id);
    }

    public List<LigneCommandeClient> findLignesById(Long id) {
        String sql = "SELECT * FROM LIGNE_COMMANDE_CLIENT WHERE commande_client_id = ?";
        return jdbcTemplate.query(sql, new BeanPropertyRowMapper<>(LigneCommandeClient.class), id);
    }

    public Map<String, Object> findDetailsById(Long id) {
        String sql = """
                SELECT c.id, c.date_commande, c.statut,
                    cl.id AS client_id, cl.nom AS client_nom, cl.prenom AS client_prenom,
                    cl.email AS client_email, cl.telephone AS client_tel
                FROM COMMANDE_CLIENT c
                JOIN CLIENT cl ON c.client_id = cl.id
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
        Map<String, Object> clientObj = new HashMap<>();
        clientObj.put("id", row.get("CLIENT_ID"));
        clientObj.put("nom", row.get("CLIENT_NOM"));
        clientObj.put("prenom", row.get("CLIENT_PRENOM"));
        clientObj.put("email", row.get("CLIENT_EMAIL"));
        clientObj.put("telephone", row.get("CLIENT_TEL"));
        commande.put("client", clientObj);
        String sqlLignes = """
                SELECT lc.id AS ligne_id, lc.quantite,
                    p.id AS plat_id, p.nom AS plat_nom,
                    p.description AS plat_desc, p.prix AS plat_prix
                FROM LIGNE_COMMANDE_CLIENT lc
                JOIN PLAT p ON lc.plat_id = p.id
                WHERE lc.commande_client_id = ?
                """;
        List<Map<String, Object>> rowsLignes = jdbcTemplate.queryForList(sqlLignes, id);
        List<Map<String, Object>> lignesFormatted = new ArrayList<>();
        for (Map<String, Object> rl : rowsLignes) {
            Map<String, Object> ligne = new HashMap<>();
            ligne.put("id", rl.get("LIGNE_ID"));
            ligne.put("quantite", rl.get("QUANTITE"));

            Map<String, Object> platObj = new HashMap<>();
            platObj.put("id", rl.get("PLAT_ID"));
            platObj.put("nom", rl.get("PLAT_NOM"));
            platObj.put("description", rl.get("PLAT_DESC"));
            platObj.put("prix", rl.get("PLAT_PRIX"));

            ligne.put("plat", platObj);
            lignesFormatted.add(ligne);
        }
        commande.put("lignes", lignesFormatted);
        return commande;
    }

    public Long save(Long clientId, String statut) {
        String sql = "INSERT INTO COMMANDE_CLIENT (client_id, date_commande, statut) VALUES (?, CURRENT_TIMESTAMP, ?)";
        KeyHolder keyHolder = new GeneratedKeyHolder();
        jdbcTemplate.update(connection -> {
            PreparedStatement ps = connection.prepareStatement(sql, new String[] { "id" });
            ps.setLong(1, clientId);
            ps.setString(2, statut);
            return ps;
        }, keyHolder);
        return keyHolder.getKey().longValue();
    }

    public void saveLigne(Long commandeId, Long platId, int quantite) {
        String sql = "INSERT INTO LIGNE_COMMANDE_CLIENT (commande_client_id, plat_id, quantite) VALUES (?, ?, ?)";
        jdbcTemplate.update(sql, commandeId, platId, quantite);
    }

    public List<Map<String, Object>> findBesoinIngredients(Long commandeId) {
        String sql = """
            SELECT pi.ingredient_id, SUM(pi.quantite_requise * lcc.quantite) as total_requis, i.stock_actuel
            FROM LIGNE_COMMANDE_CLIENT lcc
            JOIN PLAT_INGREDIENT pi ON lcc.plat_id = pi.plat_id
            JOIN INGREDIENT i ON pi.ingredient_id = i.id
            WHERE lcc.commande_client_id = ?
            GROUP BY pi.ingredient_id, i.stock_actuel
            """;
        return jdbcTemplate.queryForList(sql, commandeId);
    }

    public void updateStock(Long ingredientId, double nouveauStock) {
        jdbcTemplate.update("UPDATE INGREDIENT SET stock_actuel = ? WHERE id = ?", nouveauStock, ingredientId);
    }

    public void updateStatut(Long id, String statut) {
        jdbcTemplate.update("UPDATE COMMANDE_CLIENT SET statut = ? WHERE id = ?", statut, id);
    }

    public void deleteLignesByCommandeId(Long commandeId) {
        jdbcTemplate.update("DELETE FROM LIGNE_COMMANDE_CLIENT WHERE commande_client_id = ?", commandeId);
    }

    public void deleteCommandeById(Long id) {
        jdbcTemplate.update("DELETE FROM COMMANDE_CLIENT WHERE id = ?", id);
    }
}