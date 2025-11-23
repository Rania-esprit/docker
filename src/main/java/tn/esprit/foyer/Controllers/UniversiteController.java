package tn.esprit.foyer.Controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import tn.esprit.foyer.Services.Implements.UniversiteService;
import tn.esprit.foyer.entities.Universite;

import java.util.List;

@RestController
@RequestMapping("/universite")
public class UniversiteController {

    private final UniversiteService universiteService;

    public UniversiteController(UniversiteService universiteService) {
        this.universiteService = universiteService;
    }

    //Ajouter une université
    @PostMapping("/ajouterUniversite")
    public Universite ajouterUniversite(@RequestBody Universite universite) {
        return universiteService.saveUniversite(universite);
    }

    //Lister toutes les universités
    @GetMapping("/liste")
    public List<Universite> getAllUniversites() {
        return universiteService.getAllUniversites();
    }

    //Récupérer une université par ID
    @GetMapping("/{id}")
    public Universite getUniversiteById(@PathVariable Long id) {
        return universiteService.getUniversiteById(id);
    }
    //  Supprimer une université
    @DeleteMapping("/delete/{id}")
    public void deleteUniversite(@PathVariable Long id) {
        universiteService.deleteUniversite(id);
    }
   @GetMapping("/search/nom/{nomUniversite}")
    public List<Universite> getUniversitesByNom(@PathVariable String nomUniversite) {
        return universiteService.getUniversitesByNom(nomUniversite);
    }

    @GetMapping("/search/ville/{adress}")
    public List<Universite> getUniversitesByAdresse(String ville) {
        return  universiteService.getUniversitesByAdresse(ville);
    }
}
