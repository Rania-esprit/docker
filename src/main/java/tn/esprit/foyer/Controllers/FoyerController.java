package tn.esprit.foyer.Controllers;

import org.springframework.web.bind.annotation.*;
import tn.esprit.foyer.Services.Implements.FoyerService;
import tn.esprit.foyer.entities.Foyer;
import java.util.List;

@RestController
@RequestMapping("/foyer")
public class FoyerController {

    private final FoyerService foyerService;

    public FoyerController(FoyerService foyerService) {
        this.foyerService = foyerService;
    }

    // CRUD de base

    @PostMapping("/ajouterFoyer")
    public Foyer ajouterFoyer(@RequestBody Foyer foyer) {
        return foyerService.saveFoyer(foyer);
    }

    @GetMapping("/liste")
    public List<Foyer> getAllFoyers() {
        return foyerService.getAllFoyers();
    }

    @GetMapping("/{id}")
    public Foyer getFoyerById(@PathVariable Long id) {
        return foyerService.getFoyerById(id);
    }

    @DeleteMapping("/delete/{id}")
    public void deleteFoyer(@PathVariable Long id) {
        foyerService.deleteFoyer(id);
    }

    // Endpoints de recherche

    // Like recherche partielle par nom
    @GetMapping("/search/nom/{nomFoyer}")
    public List<Foyer> getFoyersByNom(@PathVariable String nomFoyer) {
        return foyerService.getFoyersByNom(nomFoyer);
    }

    // GreaterThan capacité supérieure à
    @GetMapping("/search/capacite/greater/{capacite}")
    public List<Foyer> getFoyersWithHighCapacity(@PathVariable Long capacite) {
        return foyerService.getFoyersWithCapacityGreaterThan(capacite);
    }

    // LessThan capacité inférieure à
    @GetMapping("/search/capacite/less/{capacite}")
    public List<Foyer> getFoyersWithLowCapacity(@PathVariable Long capacite) {
        return foyerService.getFoyersWithCapacityLessThan(capacite);
    }

    // Between capacité entre deux valeurs
    @GetMapping("/search/capacite/between/{min}/{max}")
    public List<Foyer> getFoyersWithCapacityBetween(
            @PathVariable Long min,
            @PathVariable Long max) {
        return foyerService.getFoyersWithCapacityBetween(min, max);
    }

    // IsNull foyers sans université
    @GetMapping("/sans-universite")
    public List<Foyer> getFoyersSansUniversite() {
        return foyerService.getFoyersSansUniversite();
    }

    // IsNotNull foyers avec université
    @GetMapping("/avec-universite")
    public List<Foyer> getFoyersAvecUniversite() {
        return foyerService.getFoyersAvecUniversite();
    }

    // No keyword recherche exacte
    @GetMapping("/search/exact/{nomFoyer}")
    public Foyer getFoyerByNomExact(@PathVariable String nomFoyer) {
        return foyerService.getFoyerByNomExact(nomFoyer);
    }

    // Count compter les foyers avec haute capacité
    @GetMapping("/count/high-capacity/{capacite}")
    public Long countHighCapacityFoyers(@PathVariable Long capacite) {
        return foyerService.countFoyersWithHighCapacity(capacite);
    }

    // Méthode pour affecter un foyer à une université
    @PostMapping("/affecterFoyerAUniversite/{idFoyer}/{idUniversite}")
    @ResponseBody
    public Foyer affecterFoyerAUniversite(
            @PathVariable Long idFoyer,
            @PathVariable Long idUniversite) {
        return foyerService.affecterFoyerAUniversite(idFoyer, idUniversite);
    }
    // Méthode pour affecter un foyer à une université
    @PostMapping("/desaffecterFoyerAUniversite/{idFoyer}/{idUniversite}")
    @ResponseBody
    public Foyer desaffecterFoyerAUniversite(
            @PathVariable Long idFoyer) {
        return foyerService.desaffecterFoyerAUniversite(idFoyer);
    }
    @PostMapping("/affecterCapaciteFoyers")
    @ResponseBody
    public List<Foyer> affecterCapaciteFoyers(@RequestBody List<Long> idFoyers) {
        return foyerService.affecterCapaciteAFoyer(idFoyers);
    }


}