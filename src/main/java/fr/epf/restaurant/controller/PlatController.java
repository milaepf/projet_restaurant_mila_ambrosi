package fr.epf.restaurant.controller;

import fr.epf.restaurant.dao.PlatDao;
import fr.epf.restaurant.model.Plat;

import java.util.List;
import java.util.Map;

import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

@RestController
@RequestMapping("/api/plats")
public class PlatController {

    private final PlatDao platDao;

    public PlatController(PlatDao platDao) {
        this.platDao = platDao;
    }

    @GetMapping
    public List<Plat> getAllPlats() {
        return platDao.findAll();
    }

    @PostMapping
    public void createClient(@RequestBody Plat plat) {
        platDao.save(plat);
    }

    @GetMapping("/{id}")
    public Map<String, Object> getPlat(@PathVariable Long id) {
        Map<String, Object> plat = platDao.findDetailsById(id);
        if (plat == null) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Plat non trouvé");
        }
        return plat;
    }

}
