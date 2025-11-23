package tn.esprit.foyer.Controllers;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import tn.esprit.foyer.Repository.ChambreRepository;
import tn.esprit.foyer.Services.Implements.ChambreService;
import tn.esprit.foyer.entities.Chambre;
import tn.esprit.foyer.entities.TypeChambre;

import java.util.List;

@Tag(name = "Gestion des chambres", description = "CRUD DES CHAMBRES")
@RestController
@RequestMapping("/chambres")
public class ChambreController {

    private final ChambreService chambreService;
    private final ChambreRepository chambreRepository;

    public ChambreController(ChambreService chambreService, ChambreRepository chambreRepository) {
        this.chambreService = chambreService;
        this.chambreRepository = chambreRepository;
    }

    // CRUD de base

    @PostMapping("/ajouterChambre")
    @Operation(summary = "Ajouter une chambre")
    public Chambre ajouterChambre(@RequestBody Chambre chambre) {
        return chambreService.saveChambre(chambre);
    }

    @GetMapping
    @Operation(summary = "Afficher toutes les chambres")
    public List<Chambre> getAllChambres() {
        return chambreService.getAllChambre();
    }

    @DeleteMapping("/deleteChambre/{id}")
    @Operation(summary = "Supprimer une chambre")
    public void deleteChambre(@PathVariable Long id) {
        chambreService.deleteChambre(id);
    }

    @GetMapping("/getById/{id}")
    @Operation(summary = "Récupérer une chambre par ID")
    public Chambre getChambreById(@PathVariable Long id) {
        return chambreService.getChambreById(id);
    }

    @PutMapping("/updateChambre/{id}")
    @Operation(summary = "Mettre à jour une chambre")
    public ResponseEntity<?> updateChambre(@PathVariable Long id, @RequestBody Chambre chambre) {
        try {
            Chambre updatedChambre = chambreService.updateChambre(id, chambre);
            return ResponseEntity.ok(updatedChambre);
        } catch (RuntimeException e) {
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Erreur: " + e.getMessage());
        }
    }

    // Endpoints de recherche personnalisés

    // GreaterThan  numéro supérieur à
    @GetMapping("/search/numero/greater/{numero}")
    @Operation(summary = "Chambres avec numéro supérieur à")
    public List<Chambre> getChambresWithHigherNumero(@PathVariable Long numero) {
        return chambreService.getChambresWithNumeroGreaterThan(numero);
    }

    // LessThan - numéro inférieur à
    @GetMapping("/search/numero/less/{numero}")
    @Operation(summary = "Chambres avec numéro inférieur à")
    public List<Chambre> getChambresWithLowerNumero(@PathVariable Long numero) {
        return chambreService.getChambresWithNumeroLessThan(numero);
    }

    // Between - numéro entre deux valeurs
    @GetMapping("/search/numero/between/{min}/{max}")
    @Operation(summary = "Chambres avec numéro entre deux valeurs")
    public List<Chambre> getChambresWithNumeroBetween(
            @PathVariable Long min,
            @PathVariable Long max) {
        return chambreService.getChambresWithNumeroBetween(min, max);
    }

    // Exact match - par type
    @GetMapping("/search/type/{type}")
    @Operation(summary = "Chambres par type (SIMPLE, DOUBLE, TRIPLE)")
    public List<Chambre> getChambresByType(@PathVariable TypeChambre type) {
        return chambreService.getChambresByType(type);
    }

    // IsNull - chambres sans bloc
    @GetMapping("/sans-bloc")
    @Operation(summary = "Chambres sans bloc assigné")
    public List<Chambre> getChambresSansBloc() {
        return chambreService.getChambresSansBloc();
    }

    // IsNotNull - chambres avec bloc
    @GetMapping("/avec-bloc")
    @Operation(summary = "Chambres avec bloc assigné")
    public List<Chambre> getChambresAvecBloc() {
        return chambreService.getChambresAvecBloc();
    }

    // IsNull - chambres libres
    @GetMapping("/libres")
    @Operation(summary = "Chambres libres (sans réservation)")
    public List<Chambre> getChambresLibres() {
        return chambreService.getChambresLibres();
    }

    // IsNotNull chambres occupées
    @GetMapping("/occupees")
    @Operation(summary = "Chambres occupées (avec réservation)")
    public List<Chambre> getChambresOccupees() {
        return chambreService.getChambresOccupees();
    }

    // Exact match par numéro exact
    @GetMapping("/search/exact/{numero}")
    @Operation(summary = "Chambre par numéro exact")
    public Chambre getChambreByNumeroExact(@PathVariable Long numero) {
        return chambreService.getChambreByNumeroExact(numero);
    }

    // Count par type
    @GetMapping("/count/type/{type}")
    @Operation(summary = "Compter les chambres par type")
    public Long countChambresByType(@PathVariable TypeChambre type) {
        return chambreService.countChambresByType(type);
    }

    // Count chambres libres
    @GetMapping("/count/libres")
    @Operation(summary = "Compter les chambres libres")
    public Long countChambresLibres() {
        return chambreService.countChambresLibres();
    }

    // Count - chambres occupées
    @GetMapping("/count/occupees")
    @Operation(summary = "Compter les chambres occupées")
    public Long countChambresOccupees() {
        return chambreService.countChambresOccupees();
    }
// ==================== @Query Methods ====================

    @GetMapping("/jpql/all")
    @Operation(summary = "Toutes les chambres (JPQL)")
    public List<Chambre> findAllChambresJPQL() {
        return chambreRepository.findAllChambres();
    }

    @GetMapping("/jpql/type/{type}")
    @Operation(summary = "Chambres par type (JPQL)")
    public List<Chambre> findByTypeJPQL(@PathVariable TypeChambre type) {
        return chambreRepository.findByType(type);
    }

    @GetMapping("/jpql/bloc/{nomBloc}")
    @Operation(summary = "Chambres par nom de bloc (JPQL)")
    public List<Chambre> findByNomBloc(@PathVariable String nomBloc) {
        return chambreRepository.findByNomBloc(nomBloc);
    }

    @GetMapping("/jpql/count/type/{type}")
    @Operation(summary = "Compter chambres par type (@Query JPQL)")
    public Long countChambresByTypeJPQL(@PathVariable TypeChambre type) {
        return chambreRepository.countChambresByType(type);
    }

    @PutMapping("/jpql/update-type/{id}/{type}")
    @Operation(summary = "Mettre à jour le type d'une chambre (JPQL)")
    public ResponseEntity<String> updateTypeChambre(
            @PathVariable Long id,
            @PathVariable TypeChambre type) {
        int rowsUpdated = chambreRepository.updateTypeChambre(id, type);
        if (rowsUpdated > 0) {
            return ResponseEntity.ok("Type de chambre mis à jour avec succès");
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("Chambre non trouvée");
        }
    }

    @DeleteMapping("/jpql/delete/{id}")
    @Operation(summary = "Supprimer une chambre par ID (JPQL)")
    public ResponseEntity<String> deleteChambreByIdJPQL(@PathVariable Long id) {
        try {
            chambreRepository.deleteChambreById(id);
            return ResponseEntity.ok("Chambre supprimée avec succès !");
        } catch (DataIntegrityViolationException e) {
            return ResponseEntity.status(HttpStatus.CONFLICT)
                    .body("Impossible de supprimer cette chambre : elle est liée à d'autres entités.");
        } catch (EmptyResultDataAccessException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("Aucune chambre trouvée avec l’ID " + id);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Erreur interne : " + e.getMessage());
        }
    }

    @GetMapping("/jpql/prefix/{prefix}")
    @Operation(summary = "Chambres par préfixe de numéro (ex: '10' pour 101, 102...)")
    public List<Chambre> findChambresParPrefixNumero(@PathVariable String prefix) {
        return chambreRepository.findChambresParPrefixNumero(prefix);
    }

    @DeleteMapping("/jpql/delete-par-bloc/{nomBloc}")
    @Operation(summary = "Supprimer toutes les chambres d'un bloc (JPQL)")
    public ResponseEntity<String> deleteChambresParBloc(@PathVariable String nomBloc) {
        chambreRepository.deleteChambresParBloc(nomBloc);
        return ResponseEntity.ok("Chambres du bloc " + nomBloc + " supprimées avec succès");
    }
    // 🎯 Affecter une chambre à un bloc
    @PostMapping("/affecter/{numeroChambre}/bloc/{idBloc}")
    public Chambre affecterChambreABloc(@PathVariable Long numeroChambre, @PathVariable Long idBloc) {
        return chambreService.affectatierChambreABloc(numeroChambre, idBloc);
    }

    // 🎯 Désaffecter une chambre
    @PostMapping("/desaffecter/{numeroChambre}")
    public Chambre desaffecterChambreDuBloc(@PathVariable Long numeroChambre) {
        return chambreService.desaffecterChambreDuBloc(numeroChambre);
    }
    @PostMapping("/affecterChambresABloc/{idBloc}")
    @ResponseBody
    public List<Chambre> affecterChambresABloc(
            @RequestBody List<Long> idChambres,
            @PathVariable Long idBloc) {

        return chambreService.affecterChambreABloc(idChambres, idBloc);
    }
    @PostMapping("/affecterTypeAChambre/{type}")
    @ResponseBody
    public List<Chambre> affecterTypeAChambre(
            @RequestBody List<Long> idChambres,
            @PathVariable TypeChambre type) {

        return chambreService.affecterTypeAChambre(idChambres, type);
    }

}