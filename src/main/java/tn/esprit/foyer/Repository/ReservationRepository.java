package tn.esprit.foyer.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import tn.esprit.foyer.entities.Reservation;

import java.util.Date;
import java.util.List;

@Repository
public interface ReservationRepository extends JpaRepository<Reservation, String> {
    // Like - ID partiel
    List<Reservation> findByIdReservationContains(String idReservation);
    // GreaterThan / LessThan / Between
    List<Reservation> findByAnneeUniversitaireGreaterThan(Date dateDebut);
    List<Reservation> findByAnneeUniversitaireLessThan(Date dateFin);
    List<Reservation> findByAnneeUniversitaireBetween(Date dateDebut, Date dateFin);
    List<Reservation> findByEtudiantsIsNull();
    List<Reservation> findByEtudiantsIsNotNull();
    List<Reservation> findByChambreIsNull();
    List<Reservation> findByChambreIsNotNull();

    // Exact
    Reservation findByIdReservation(String idReservation);
    List<Reservation> findByAnneeUniversitaire(Date anneeUniversitaire);

    // Count
    Long countByAnneeUniversitaire(Date anneeUniversitaire);
    Long countByAnneeUniversitaireGreaterThan(Date dateDebut);
    Long countByEtudiantsIsNotNullAndChambreIsNotNull();
}
