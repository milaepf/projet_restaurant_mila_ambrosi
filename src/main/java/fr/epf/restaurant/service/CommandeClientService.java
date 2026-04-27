package fr.epf.restaurant.service;


import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import fr.epf.restaurant.dao.CommandeClientDao;
import fr.epf.restaurant.dto.CreerCommandeClientRequest;
import fr.epf.restaurant.exception.StockInsuffisantException;


@Service
public class CommandeClientService {
    private final CommandeClientDao commandeClientDao;

    public CommandeClientService(CommandeClientDao commandeClientDao) {
        this.commandeClientDao = commandeClientDao;
    }


    @Transactional
    public Map<String, Object> creerEtRenvoyer(CreerCommandeClientRequest request) {
        Long commandeId = commandeClientDao.save(request.getClientId(), "EN_ATTENTE");
        if (request.getLignes() != null) {
            for (CreerCommandeClientRequest.LigneCommandeRequest ligne : request.getLignes()) {
                commandeClientDao.saveLigne(commandeId, ligne.getPlatId(), ligne.getQuantite());
            }
        }
        return commandeClientDao.findDetailsById(commandeId);
    }

    @Transactional
    public void preparerCommande(Long id) {
        List<Map<String, Object>> besoins = commandeClientDao.findBesoinIngredients(id);

        for (Map<String, Object> besoin : besoins) {
            double requis = ((Number) besoin.get("TOTAL_REQUIS")).doubleValue();
            double actuel = ((Number) besoin.get("STOCK_ACTUEL")).doubleValue();

            if (actuel < requis) {
            throw new StockInsuffisantException("Stock insuffisant pour l'ingrédient " + besoin.get("INGREDIENT_ID"));
            }
        }

        for (Map<String, Object> besoin : besoins) {
            Long ingId = ((Number) besoin.get("INGREDIENT_ID")).longValue();
            double requis = ((Number) besoin.get("TOTAL_REQUIS")).doubleValue();
            double actuel = ((Number) besoin.get("STOCK_ACTUEL")).doubleValue();

            commandeClientDao.updateStock(ingId, actuel - requis);
        }
        commandeClientDao.updateStatut(id, "EN_PREPARATION");
    }

    @Transactional
    public void servirCommande(Long id) {
        commandeClientDao.updateStatut(id, "SERVIE");
    }

    @Transactional
    public void supprimerCommande(Long id) {
        commandeClientDao.deleteLignesByCommandeId(id);
        commandeClientDao.deleteCommandeById(id);
    }
}