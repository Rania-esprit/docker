package tn.esprit.foyer.Controllers;

import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.*;
import tn.esprit.foyer.Services.Implements.ReservationService;
import tn.esprit.foyer.entities.Etudiant;
import tn.esprit.foyer.entities.Reservation;

import java.util.Date;
import java.util.List;

@RestController
@RequestMapping("/reservation") // Corrigé: "resevation" -> "reservation"
public class ReservationController {

    private final ReservationService reservationService;

    public ReservationController(ReservationService reservationService) {
        this.reservationService = reservationService;
    }

    // CRUD de base

    @PostMapping("/ajouterReservation") // Corrigé: "ajouterResevation" -> "ajouterReservation"
    public Reservation ajouterReservation(@RequestBody Reservation reservation) {
        return reservationService.saveReservation(reservation);
    }

    @GetMapping("/liste")
    public List<Reservation> getAllReservations() {
        return reservationService.getAllReservations();
    }

    @GetMapping("/{id}")
    public Reservation getReservationById(@PathVariable String id) {
        return reservationService.getReservationById(id);
    }

    @DeleteMapping("/delete/{id}")
    public void deleteReservation(@PathVariable String id) {
        reservationService.deleteReservation(id);
    }

    // Endpoints de recherche

    // Like - recherche partielle par ID
    @GetMapping("/search/id/{idReservation}")
    public List<Reservation> getReservationsByIdPartiel(@PathVariable String idReservation) {
        return reservationService.getReservationsByIdPartiel(idReservation);
    }

    // GreaterThan - réservations après une date
    @GetMapping("/search/annee/apres/{date}")
    public List<Reservation> getReservationsApres(
            @PathVariable @DateTimeFormat(pattern = "yyyy-MM-dd") Date date) {
        return reservationService.getReservationsApres(date);
    }

    // LessThan - réservations avant une date
    @GetMapping("/search/annee/avant/{date}")
    public List<Reservation> getReservationsAvant(
            @PathVariable @DateTimeFormat(pattern = "yyyy-MM-dd") Date date) {
        return reservationService.getReservationsAvant(date);
    }

    // Between - réservations entre deux dates
    @GetMapping("/search/annee/entre/{dateDebut}/{dateFin}")
    public List<Reservation> getReservationsEntre(
            @PathVariable @DateTimeFormat(pattern = "yyyy-MM-dd") Date dateDebut,
            @PathVariable @DateTimeFormat(pattern = "yyyy-MM-dd") Date dateFin) {
        return reservationService.getReservationsEntre(dateDebut, dateFin);
    }

    // IsNull - réservations sans étudiants
    @GetMapping("/sans-etudiants")
    public List<Reservation> getReservationsSansEtudiants() {
        return reservationService.getReservationsSansEtudiants();
    }

    // IsNotNull - réservations avec étudiants
    @GetMapping("/avec-etudiants")
    public List<Reservation> getReservationsAvecEtudiants() {
        return reservationService.getReservationsAvecEtudiants();
    }

    // IsNull - réservations sans chambres
    @GetMapping("/sans-chambres")
    public List<Reservation> getReservationsSansChambres() {
        return reservationService.getReservationsSansChambres();
    }

    // IsNotNull - réservations avec chambres
    @GetMapping("/avec-chambres")
    public List<Reservation> getReservationsAvecChambres() {
        return reservationService.getReservationsAvecChambres();
    }

    // No keyword - recherche exacte par ID
    @GetMapping("/search/exact/{idReservation}")
    public Reservation getReservationByIdExact(@PathVariable String idReservation) {
        return reservationService.getReservationByIdExact(idReservation);
    }

    // No keyword - recherche par année universitaire exacte
    @GetMapping("/search/annee/{anneeUniversitaire}")
    public List<Reservation> getReservationsByAnneeUniversitaire(
            @PathVariable @DateTimeFormat(pattern = "yyyy-MM-dd") Date anneeUniversitaire) {
        return reservationService.getReservationsByAnneeUniversitaire(anneeUniversitaire);
    }

    // Count - compter les réservations par année universitaire
    @GetMapping("/count/annee/{anneeUniversitaire}")
    public Long countReservationsByAnneeUniversitaire(
            @PathVariable @DateTimeFormat(pattern = "yyyy-MM-dd") Date anneeUniversitaire) {
        return reservationService.countReservationsByAnneeUniversitaire(anneeUniversitaire);
    }

    // Count - compter les réservations après une date
    @GetMapping("/count/annee/apres/{date}")
    public Long countReservationsApres(
            @PathVariable @DateTimeFormat(pattern = "yyyy-MM-dd") Date date) {
        return reservationService.countReservationsApres(date);
    }

    // Count - compter les réservations valides
    @GetMapping("/count/valides")
    public Long countReservationsValides() {
        return reservationService.countReservationsValides();
    }
    @PostMapping("/affecterReservationsAChambre/{idChambre}")
    @ResponseBody
    public List<Reservation> affecterReservationsAChambre(
            @RequestBody List<String> idReservations,
            @PathVariable Long idChambre) {

        return reservationService.affecterReservationAChambre(idReservations, idChambre);
    }
    @PostMapping("/affecterReservationAEtudiant/{reservationId}/{etudiantId}")
    @ResponseBody
    public Etudiant affecterReservationAEtudiant(
            @PathVariable String reservationId,
            @PathVariable Long etudiantId) {

        return reservationService.affecterReservationAEtudiant(reservationId, etudiantId);
}
}