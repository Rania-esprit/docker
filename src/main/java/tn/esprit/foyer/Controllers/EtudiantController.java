package tn.esprit.foyer.Controllers;

import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.*;
import tn.esprit.foyer.Services.Implements.EtudiantService;
import tn.esprit.foyer.entities.Etudiant;

import java.util.Date;
import java.util.List;

@RestController
@RequestMapping("/etudiant")
public class EtudiantController {

    private final EtudiantService etudiantService;

    public EtudiantController(EtudiantService etudiantService) {
        this.etudiantService = etudiantService;
    }

    // CRUD de base

    @PostMapping("/ajouterEtudiant")
    public Etudiant ajouterEtudiant(@RequestBody Etudiant etudiant) {
        return etudiantService.saveEtudiant(etudiant);
    }

    @GetMapping("/liste")
    public List<Etudiant> getAllEtudiants() {
        return etudiantService.getAllEtudiants();
    }

    @GetMapping("/{id}")
    public Etudiant getEtudiantById(@PathVariable Long id) {
        return etudiantService.getEtudiantById(id);
    }

    @DeleteMapping("/delete/{id}")
    public void deleteEtudiant(@PathVariable Long id) {
        etudiantService.deleteEtudiantById(id);
    }

    // Endpoints de recherche

    // Like - recherche partielle par nom
    @GetMapping("/search/nom/{nomET}")
    public List<Etudiant> getEtudiantsByNom(@PathVariable String nomET) {
        return etudiantService.getEtudiantsByNom(nomET);
    }

    // Like - recherche partielle par prénom
    @GetMapping("/search/prenom/{prenomET}")
    public List<Etudiant> getEtudiantsByPrenom(@PathVariable String prenomET) {
        return etudiantService.getEtudiantsByPrenom(prenomET);
    }

    // Like - recherche partielle par école
    @GetMapping("/search/ecole/{ecole}")
    public List<Etudiant> getEtudiantsByEcolePartiel(@PathVariable String ecole) {
        return etudiantService.getEtudiantsByEcolePartiel(ecole);
    }

    // GreaterThan - nés après une date
    @GetMapping("/search/date-naissance/apres/{date}")
    public List<Etudiant> getEtudiantsNeesApres(
            @PathVariable @DateTimeFormat(pattern = "yyyy-MM-dd") Date date) {
        return etudiantService.getEtudiantsNeesApres(date);
    }

    // LessThan - nés avant une date
    @GetMapping("/search/date-naissance/avant/{date}")
    public List<Etudiant> getEtudiantsNeesAvant(
            @PathVariable @DateTimeFormat(pattern = "yyyy-MM-dd") Date date) {
        return etudiantService.getEtudiantsNeesAvant(date);
    }

    // Between - nés entre deux dates
    @GetMapping("/search/date-naissance/entre/{dateDebut}/{dateFin}")
    public List<Etudiant> getEtudiantsNeesEntre(
            @PathVariable @DateTimeFormat(pattern = "yyyy-MM-dd") Date dateDebut,
            @PathVariable @DateTimeFormat(pattern = "yyyy-MM-dd") Date dateFin) {
        return etudiantService.getEtudiantsNeesEntre(dateDebut, dateFin);
    }

    // IsNull - étudiants sans école
    @GetMapping("/sans-ecole")
    public List<Etudiant> getEtudiantsSansEcole() {
        return etudiantService.getEtudiantsSansEcole();
    }

    // IsNotNull - étudiants avec école
    @GetMapping("/avec-ecole")
    public List<Etudiant> getEtudiantsAvecEcole() {
        return etudiantService.getEtudiantsAvecEcole();
    }

    // No keyword - recherche exacte par nom
    @GetMapping("/search/exact/nom/{nomET}")
    public Etudiant getEtudiantByNomExact(@PathVariable String nomET) {
        return etudiantService.getEtudiantByNomExact(nomET);
    }

    // No keyword - recherche par CIN
    @GetMapping("/search/cin/{cin}")
    public Etudiant getEtudiantByCin(@PathVariable long cin) {
        return etudiantService.getEtudiantByCin(cin);
    }

    // No keyword - recherche exacte par école
    @GetMapping("/search/exact/ecole/{ecole}")
    public List<Etudiant> getEtudiantsByEcoleExact(@PathVariable String ecole) {
        return etudiantService.getEtudiantsByEcoleExact(ecole);
    }

    // Count - compter les étudiants par école
    @GetMapping("/count/ecole/{ecole}")
    public Long countEtudiantsByEcole(@PathVariable String ecole) {
        return etudiantService.countEtudiantsByEcole(ecole);
    }

    // Count - compter les étudiants nés après une date
    @GetMapping("/count/date-naissance/apres/{date}")
    public Long countEtudiantsNeesApres(
            @PathVariable @DateTimeFormat(pattern = "yyyy-MM-dd") Date date) {
        return etudiantService.countEtudiantsNeesApres(date);
    }
}