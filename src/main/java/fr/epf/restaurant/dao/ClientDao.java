package fr.epf.restaurant.dao;

import fr.epf.restaurant.model.Client;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public class ClientDao {
    private final JdbcTemplate jdbcTemplate;

    public ClientDao(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public List<Client> findAll() {
        String sql = "SELECT * FROM CLIENT";
        return jdbcTemplate.query(sql, new BeanPropertyRowMapper<>(Client.class));
    }

    public void save(Client client) {
        String sql = "INSERT INTO CLIENT (nom, prenom, email, telephone) VALUES (?, ?, ?, ?)";
        jdbcTemplate.update(sql, client.getNom(), client.getPrenom(), client.getEmail(), client.getTelephone());
    }

    public Client findById(Long id) {
        return jdbcTemplate.queryForObject("SELECT * FROM CLIENT WHERE id = ?",
                new BeanPropertyRowMapper<>(Client.class), id);
    }
}