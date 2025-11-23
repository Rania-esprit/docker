package tn.esprit.foyer.Controllers;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.transaction.Transactional;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import tn.esprit.foyer.Repository.BlocRepository;
import tn.esprit.foyer.Services.Implements.BlocService;
import tn.esprit.foyer.entities.Bloc;

import java.util.List;

@Tag(name = "Gestion des blocs", description = "CRUD des Blocs")
@RestController
@RequestMapping("/bloc")
public class BlocController {

    private final BlocService blocService;
private final BlocRepository blocRepository;
    public BlocController(BlocService blocService , BlocRepository blocRepository) {
        this.blocService = blocService;
        this.blocRepository = blocRepository;
    }

    // CRUD de base

    @PostMapping("/ajouterbloc")
    @Operation(summary = "Ajouter un bloc")
    public Bloc ajouterbloc(@RequestBody Bloc bloc) {
        return blocService.saveBloc(bloc);
    }

    @DeleteMapping("/deleteBloc/{id}")
    @Operation(summary = "Supprimer un bloc")
    public void deleteBloc(@PathVariable Long id) {
        blocService.deleteBloc(id);
    }

    @GetMapping("/getById/{id}")
    @Operation(summary = "Récupérer un bloc par ID")
    public Bloc getBlocById(@PathVariable Long id) {
        return blocService.getBlocById(id);
    }

    @GetMapping("/listeBloc")
    @Operation(summary = "Afficher tous les blocs")
    public List<Bloc> getAllBlocs() {
        return blocService.getAllBlocs();
    }

    // Endpoints de recherche personnalisés

    // Like - recherche partielle par nom
    @GetMapping("/search/nom/{nomBloc}")
    @Operation(summary = "Rechercher des blocs par nom (partiel)")
    public List<Bloc> getBlocsByNom(@PathVariable String nomBloc) {
        return blocService.getBlocsByNom(nomBloc);
    }

    // GreaterThan - capacité supérieure à
    @GetMapping("/search/capacite/greater/{capacite}")
    @Operation(summary = "Blocs avec capacité supérieure à")
    public List<Bloc> getBlocsWithHighCapacity(@PathVariable Long capacite) {
        return blocService.getBlocsWithCapacityGreaterThan(capacite);
    }

    // LessThan - capacité inférieure à
    @GetMapping("/search/capacite/less/{capacite}")
    @Operation(summary = "Blocs avec capacité inférieure à")
    public List<Bloc> getBlocsWithLowCapacity(@PathVariable Long capacite) {
        return blocService.getBlocsWithCapacityLessThan(capacite);
    }

    // Between - capacité entre deux valeurs
    @GetMapping("/search/capacite/between/{min}/{max}")
    @Operation(summary = "Blocs avec capacité entre deux valeurs")
    public List<Bloc> getBlocsWithCapacityBetween(
            @PathVariable Long min,
            @PathVariable Long max) {
        return blocService.getBlocsWithCapacityBetween(min, max);
    }

    // IsNull - blocs sans foyer
    @GetMapping("/sans-foyer")
    @Operation(summary = "Blocs sans foyer assigné")
    public List<Bloc> getBlocsSansFoyer() {
        return blocService.getBlocsSansFoyer();
    }

    // IsNotNull - blocs avec foyer
    @GetMapping("/avec-foyer")
    @Operation(summary = "Blocs avec foyer assigné")
    public List<Bloc> getBlocsAvecFoyer() {
        return blocService.getBlocsAvecFoyer();
    }

    // IsNull - blocs sans chambres
    @GetMapping("/sans-chambres")
    @Operation(summary = "Blocs sans chambres")
    public List<Bloc> getBlocsSansChambres() {
        return blocService.getBlocsSansChambres();
    }

    // IsNotNull - blocs avec chambres
    @GetMapping("/avec-chambres")
    @Operation(summary = "Blocs avec chambres")
    public List<Bloc> getBlocsAvecChambres() {
        return blocService.getBlocsAvecChambres();
    }

    // Exact match - recherche exacte par nom
    @GetMapping("/search/exact/{nomBloc}")
    @Operation(summary = "Bloc par nom exact")
    public Bloc getBlocByNomExact(@PathVariable String nomBloc) {
        return blocService.getBlocByNomExact(nomBloc);
    }

    // Count - compter les blocs avec haute capacité
    @GetMapping("/count/high-capacity/{capacite}")
    @Operation(summary = "Compter les blocs avec capacité élevée")
    public Long countBlocsWithHighCapacity(@PathVariable Long capacite) {
        return blocService.countBlocsWithHighCapacity(capacite);
    }

    // Count - compter les blocs sans foyer
    @GetMapping("/count/sans-foyer")
    @Operation(summary = "Compter les blocs sans foyer")
    public Long countBlocsSansFoyer() {
        return blocService.countBlocsSansFoyer();
    }
    /// ==================== SELECT ====================

    @GetMapping("/jpql/with-foyer")
    @Operation(summary = "Tous les blocs avec leurs foyers (JPQL)")
    public List<Bloc> findAllBlocsWithFoyer() {
        return blocRepository.findAllBlocsWithFoyer();
    }

    @GetMapping("/jpql/with-chambres")
    @Operation(summary = "Tous les blocs avec leurs chambres (JPQL)")
    public List<Bloc> findAllBlocsWithChambres() {
        return blocRepository.findAllBlocsWithChambres();
    }

    @GetMapping("/jpql/by-foyer/{nomFoyer}")
    @Operation(summary = "Blocs par nom de foyer (JPQL)")
    public List<Bloc> findBlocsByNomFoyer(@PathVariable String nomFoyer) {
        return blocRepository.findBlocsByNomFoyer(nomFoyer);
    }

    @GetMapping("/jpql/more-than/{nombreChambres}/chambres")
    @Operation(summary = "Blocs avec plus de X chambres (JPQL)")
    public List<Bloc> findBlocsWithMoreThanXChambres(@PathVariable int nombreChambres) {
        return blocRepository.findBlocsWithMoreThanXChambres(nombreChambres);
    }

    @GetMapping("/jpql/prefix/{prefix}")
    @Operation(summary = "Blocs dont le nom commence par un préfixe (JPQL)")
    public List<Bloc> findBlocsByNomPrefix(@PathVariable String prefix) {
        return blocRepository.findBlocsByNomPrefix(prefix);
    }


    // ==================== COUNT ====================

    @GetMapping("/jpql/count/chambres/{idBloc}")
    @Operation(summary = "Compter les chambres d'un bloc (JPQL)")
    public Long countChambresInBloc(@PathVariable Long idBloc) {
        return blocRepository.countChambresInBloc(idBloc);
    }

    @GetMapping("/jpql/count/by-foyer/{nomFoyer}")
    @Operation(summary = "Compter les blocs par nom de foyer (JPQL)")
    public Long countBlocsByNomFoyer(@PathVariable String nomFoyer) {
        return blocRepository.countBlocsByNomFoyer(nomFoyer);
    }

    @GetMapping("/jpql/count/capacite-range/{min}/{max}")
    @Operation(summary = "Compter les blocs avec capacité dans un intervalle (JPQL)")
    public Long countBlocsByCapaciteRange(@PathVariable Long min, @PathVariable Long max) {
        return blocRepository.countBlocsByCapaciteRange(min, max);
    }

    // ==================== UPDATE ====================
    @Transactional
    @PutMapping("/jpql/update-capacite/{id}/{capacite}")
    @Operation(summary = "Mettre à jour la capacité d'un bloc (JPQL)")
    public ResponseEntity<String> updateCapaciteBloc(@PathVariable Long id, @PathVariable Long capacite) {
        int rowsUpdated = blocRepository.updateCapaciteBloc(id, capacite);
        return rowsUpdated > 0
                ? ResponseEntity.ok("Capacité du bloc mise à jour avec succès")
                : ResponseEntity.status(HttpStatus.NOT_FOUND).body("Bloc non trouvé");
    }

    @Transactional
    @PutMapping("/jpql/update-nom/{id}/{nom}")
    @Operation(summary = "Mettre à jour le nom d'un bloc (JPQL)")
    public ResponseEntity<String> updateNomBloc(@PathVariable Long id, @PathVariable String nom) {
        int rowsUpdated = blocRepository.updateNomBloc(id, nom);
        return rowsUpdated > 0
                ? ResponseEntity.ok("Nom du bloc mis à jour avec succès")
                : ResponseEntity.status(HttpStatus.NOT_FOUND).body("Bloc non trouvé");
    }

    @Transactional
    @PutMapping("/jpql/assign-foyer/{idBloc}/{idFoyer}")
    @Operation(summary = "Assigner un foyer à un bloc (JPQL)")
    public ResponseEntity<String> assignFoyerToBloc(@PathVariable Long idBloc, @PathVariable Long idFoyer) {
        int rowsUpdated = blocRepository.assignFoyerToBloc(idBloc, idFoyer);
        return rowsUpdated > 0
                ? ResponseEntity.ok("Foyer assigné au bloc avec succès")
                : ResponseEntity.status(HttpStatus.NOT_FOUND).body("Bloc non trouvé");
    }

    @Transactional
    @PutMapping("/jpql/augmenter-capacite/{pourcentage}")
    @Operation(summary = "Augmenter la capacité de tous les blocs (JPQL)")
    public ResponseEntity<String> augmenterCapaciteTousBlocs(@PathVariable int pourcentage) {
        int rowsUpdated = blocRepository.augmenterCapaciteTousBlocs(pourcentage);
        return ResponseEntity.ok(rowsUpdated + " blocs mis à jour avec succès");
    }

    // ==================== DELETE ====================
    @Transactional
    @DeleteMapping("/jpql/delete-by-nom/{nomBloc}")
    @Operation(summary = "Supprimer un bloc par nom (JPQL)")
    public ResponseEntity<String> deleteBlocByNom(@PathVariable String nomBloc) {
        blocRepository.deleteBlocByNom(nomBloc);
        return ResponseEntity.ok("Bloc supprimé avec succès");
    }

    @Transactional
    @DeleteMapping("/jpql/delete-sans-foyer")
    @Operation(summary = "Supprimer tous les blocs sans foyer (JPQL)")
    public ResponseEntity<String> deleteBlocsSansFoyer() {
        blocRepository.deleteBlocsSansFoyer();
        return ResponseEntity.ok("Blocs sans foyer supprimés avec succès");
    }

    @Transactional
    @DeleteMapping("/jpql/delete-low-capacity/{capacite}")
    @Operation(summary = "Supprimer les blocs avec capacité inférieure à X (JPQL)")
    public ResponseEntity<String> deleteBlocsWithLowCapacity(@PathVariable Long capacite) {
        blocRepository.deleteBlocsWithLowCapacity(capacite);
        return ResponseEntity.ok("Blocs avec faible capacité supprimés avec succès");
    }

    @Transactional
    @DeleteMapping("/jpql/delete-by-foyer/{nomFoyer}")
    @Operation(summary = "Supprimer tous les blocs d'un foyer (JPQL)")
    public ResponseEntity<String> deleteBlocsByNomFoyer(@PathVariable String nomFoyer) {
        blocRepository.deleteBlocsByNomFoyer(nomFoyer);
        return ResponseEntity.ok("Blocs du foyer " + nomFoyer + " supprimés avec succès");
    }

    @PostMapping("/affecterBlocsAFoyer/{idFoyer}")
    @ResponseBody
    public List<Bloc> affecterBlocsAFoyer(
            @RequestBody List<Long> idBloc,
            @PathVariable Long idFoyer) {
        return blocService.affecterBlocsAFoyer(idBloc, idFoyer);
    }
}