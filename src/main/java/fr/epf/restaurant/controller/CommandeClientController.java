package fr.epf.restaurant.controller;

import java.util.List;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import fr.epf.restaurant.dao.CommandeClientDao;
import fr.epf.restaurant.dto.CreerCommandeClientRequest;
import fr.epf.restaurant.exception.ResourceNotFoundException;
import fr.epf.restaurant.exception.StockInsuffisantException;
import fr.epf.restaurant.service.CommandeClientService;

@RestController
@RequestMapping("/api/commandes/client")
public class CommandeClientController {

    private final CommandeClientDao commandeClientDao;
    private final CommandeClientService commandeClientService;

    public CommandeClientController(CommandeClientDao commandeClientDao, CommandeClientService commandeClientService) {
        this.commandeClientDao = commandeClientDao;
        this.commandeClientService = commandeClientService;
    }

    @GetMapping
    public List<Map<String, Object>> getAllCommandes() {
        return commandeClientDao.findAll();
    }

    @GetMapping("/{id}")
    public Map<String, Object> getById(@PathVariable Long id) {
        Map<String, Object> commande = commandeClientDao.findDetailsById(id);
        if (commande == null) {
            throw new ResourceNotFoundException("Commande client non trouvée");
        }
        return commande;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Map<String, Object> creerCommande(@RequestBody CreerCommandeClientRequest request) {
        return commandeClientService.creerEtRenvoyer(request);
    }

    @PutMapping("/{id}/preparer")
    public ResponseEntity<Void> preparer(@PathVariable Long id) {
        try {
            commandeClientService.preparerCommande(id);
            return ResponseEntity.ok().build();
        } catch (StockInsuffisantException e) {
            return ResponseEntity.unprocessableEntity().build();
        }
    }

    @PutMapping("/{id}/servir")
    public ResponseEntity<Void> servir(@PathVariable Long id) {
        commandeClientService.servirCommande(id);
        return ResponseEntity.ok().build();
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteCommande(@PathVariable Long id) {
        commandeClientService.supprimerCommande(id);
    }

}