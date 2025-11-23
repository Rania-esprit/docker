package tn.esprit.foyer.Services;

import tn.esprit.foyer.entities.Etudiant;
import tn.esprit.foyer.entities.Reservation;
import java.util.List;

public interface IReservationService {
    Reservation saveReservation(Reservation reservation);
    List<Reservation> getAllReservations();
    Reservation getReservationById(String idReservation);
    void deleteReservation(String idReservation);

    List<Reservation> affecterReservationAChambre(List<String> idReservations, Long idChambre);
    Etudiant affecterReservationAEtudiant(String reservationId, Long etudiantId);
}
