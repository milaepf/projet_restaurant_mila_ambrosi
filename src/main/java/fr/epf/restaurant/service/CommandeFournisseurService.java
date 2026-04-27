package fr.epf.restaurant.service;

import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import fr.epf.restaurant.dao.CommandeFournisseurDao;
import fr.epf.restaurant.dto.CreerCommandeFournisseurRequest;

@Service
public class CommandeFournisseurService {

    private final CommandeFournisseurDao commandeFournisseurDao;

    public CommandeFournisseurService(CommandeFournisseurDao commandeFournisseurDao) {
        this.commandeFournisseurDao = commandeFournisseurDao;
    }

    @Transactional
    public Map<String, Object> creerCommande(CreerCommandeFournisseurRequest request) {
        Long id = commandeFournisseurDao.save(request.getFournisseurId(), "EN_ATTENTE");
        for (var ligne : request.getLignes()) {
            commandeFournisseurDao.saveLigne(id, ligne.getIngredientId(), ligne.getQuantite(), ligne.getPrixUnitaire());
        }
        return commandeFournisseurDao.findDetailsById(id);
    }

    @Transactional
    public void envoyerCommande(Long id) {
        commandeFournisseurDao.updateStatut(id, "ENVOYEE");
    }

    @Transactional
    public void recevoirCommande(Long id) {
        List<Map<String, Object>> lignes = commandeFournisseurDao.findLignesByCommandeId(id);
        for (Map<String, Object> ligne : lignes) {
            Long ingredientId = ((Number) ligne.get("INGREDIENT_ID")).longValue();
            int quantite = ((Number) ligne.get("QUANTITE_COMMANDEE")).intValue();
            commandeFournisseurDao.ajouterStock(ingredientId, quantite);
        }
        commandeFournisseurDao.updateStatut(id, "RECUE");
    }

    @Transactional
    public void supprimerCommande(Long id) {
        commandeFournisseurDao.deleteLignesByCommandeId(id);
        commandeFournisseurDao.deleteCommandeById(id);
    }

}