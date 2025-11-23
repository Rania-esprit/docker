package tn.esprit.foyer.Services.Implements;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import tn.esprit.foyer.Repository.ChambreRepository;
import tn.esprit.foyer.Repository.EtudiantRepository;
import tn.esprit.foyer.Repository.ReservationRepository;
import tn.esprit.foyer.Services.IReservationService;
import tn.esprit.foyer.entities.Chambre;
import tn.esprit.foyer.entities.Etudiant;
import tn.esprit.foyer.entities.Reservation;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

@Service
public class ReservationService implements IReservationService {

    @Autowired
    private ReservationRepository reservationRepository;
private ChambreRepository chambreRepository;
private EtudiantRepository etudiantRepository;

    public ReservationService(ReservationRepository reservationRepository, ChambreRepository chambreRepository,EtudiantRepository etudiantRepository) {
        this.reservationRepository = reservationRepository;
        this.chambreRepository = chambreRepository;
        this.etudiantRepository = etudiantRepository;

    }
    @Override
    public Reservation saveReservation(Reservation reservation) {
        return reservationRepository.save(reservation);
    }

    @Override
    public List<Reservation> getAllReservations() {
        return reservationRepository.findAll();
    }

    @Override
    public Reservation getReservationById(String idReservation) {
        return reservationRepository.findById(idReservation).orElse(null);
    }

    @Override
    public void deleteReservation(String idReservation) {
        reservationRepository.deleteById(idReservation);
    }

    // ---- Recherches personnalisées ----
    public List<Reservation> getReservationsByIdPartiel(String idReservation) {
        return reservationRepository.findByIdReservationContains(idReservation);
    }

    public List<Reservation> getReservationsApres(Date dateDebut) {
        return reservationRepository.findByAnneeUniversitaireGreaterThan(dateDebut);
    }

    public List<Reservation> getReservationsAvant(Date dateFin) {
        return reservationRepository.findByAnneeUniversitaireLessThan(dateFin);
    }

    public List<Reservation> getReservationsEntre(Date dateDebut, Date dateFin) {
        return reservationRepository.findByAnneeUniversitaireBetween(dateDebut, dateFin);
    }

    public List<Reservation> getReservationsSansEtudiants() {
        return reservationRepository.findByEtudiantsIsNull();
    }

    public List<Reservation> getReservationsAvecEtudiants() {
        return reservationRepository.findByEtudiantsIsNotNull();
    }

    public List<Reservation> getReservationsSansChambres() {
        return reservationRepository.findByChambreIsNull();
    }

    public List<Reservation> getReservationsAvecChambres() {
        return reservationRepository.findByChambreIsNotNull();
    }

    public Reservation getReservationByIdExact(String idReservation) {
        return reservationRepository.findByIdReservation(idReservation);
    }

    public List<Reservation> getReservationsByAnneeUniversitaire(Date anneeUniversitaire) {
        return reservationRepository.findByAnneeUniversitaire(anneeUniversitaire);
    }

    public Long countReservationsByAnneeUniversitaire(Date anneeUniversitaire) {
        return reservationRepository.countByAnneeUniversitaire(anneeUniversitaire);
    }

    public Long countReservationsApres(Date dateDebut) {
        return reservationRepository.countByAnneeUniversitaireGreaterThan(dateDebut);
    }

    public Long countReservationsValides() {
        return reservationRepository.countByEtudiantsIsNotNullAndChambreIsNotNull();
    }
@Override
public List<Reservation> affecterReservationAChambre(List<String> idReservations, Long idChambre) {
        Chambre chambre = chambreRepository.findById(idChambre).get();
        List<Reservation> reservations = reservationRepository.findAllById(idReservations);
        reservations.forEach(reservation -> reservation.setChambre(chambre));
        return reservationRepository.saveAll(reservations);
    }
    @Override
    public Etudiant affecterReservationAEtudiant(String reservationId, Long etudiantId) {
        Reservation reservation = reservationRepository.findById(reservationId).get();
        Etudiant etudiant = etudiantRepository.findById(etudiantId).get();
        List<Etudiant> etudiantsMiseAJour = new ArrayList<>();
        if (reservation.getEtudiants() != null) {
            etudiantsMiseAJour = reservation.getEtudiants();
        }
        etudiantsMiseAJour.add(etudiant);
        reservation.setEtudiants(etudiantsMiseAJour);
        reservationRepository.save(reservation);
        return etudiant;
    }

}
