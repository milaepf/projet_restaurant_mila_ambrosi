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
import org.springframework.web.server.ResponseStatusException;

import fr.epf.restaurant.dao.CommandeFournisseurDao;
import fr.epf.restaurant.dto.CreerCommandeFournisseurRequest;

import fr.epf.restaurant.service.CommandeFournisseurService;

@RestController
@RequestMapping("/api/commandes/fournisseur")
public class CommandeFournisseurController {

    private final CommandeFournisseurDao commandeFournisseurDao;
    private final CommandeFournisseurService commandeFournisseurService;

    public CommandeFournisseurController(CommandeFournisseurDao commandeFournisseurDao,
            CommandeFournisseurService commandeFournisseurService) {
        this.commandeFournisseurDao = commandeFournisseurDao;
        this.commandeFournisseurService = commandeFournisseurService;
    }

    @GetMapping
    public List<Map<String, Object>> getAll() {
        return commandeFournisseurDao.findAll();
    }

    @GetMapping("/{id}")
    public Map<String, Object> getCommandeFournisseurDetail(@PathVariable Long id) {
        Map<String, Object> details = commandeFournisseurDao.findDetailsById(id);
        if (details == null) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Commande fournisseur non trouvée");
        }
        return details;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Map<String, Object> creer(@RequestBody CreerCommandeFournisseurRequest request) {
        return commandeFournisseurService.creerCommande(request);
    }

    @PutMapping("/{id}/envoyer")
    public void envoyer(@PathVariable Long id) {
        commandeFournisseurService.envoyerCommande(id);
    }

    @PutMapping("/{id}/recevoir")
    public ResponseEntity<Void> recevoir(@PathVariable Long id) {
        commandeFournisseurService.recevoirCommande(id);
        return ResponseEntity.ok().build();
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void supprimer(@PathVariable Long id) {
        commandeFournisseurService.supprimerCommande(id);
    }

}