package tn.esprit.foyer.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import tn.esprit.foyer.entities.Etudiant;

import java.util.Date;
import java.util.List;

@Repository
public interface EtudiantRepository extends JpaRepository<Etudiant, Long> {

    // Like - recherche partielle par nom
    List<Etudiant> findBynomETContains(String nomET);
    List<Etudiant> findByprenomETContains(String prenomET);
    List<Etudiant> findByecoleContains(String ecole);
    List<Etudiant> findBydateNaissanceGreaterThan(Date dateDebut);
    List<Etudiant> findBydateNaissanceLessThan(Date dateFin);
    List<Etudiant> findBydateNaissanceBetween(Date dateDebut, Date dateFin);
    List<Etudiant> findByecoleIsNull();
    List<Etudiant> findByecoleIsNotNull();
    Etudiant findBynomET(String nomET);
    Etudiant findBycin(long cin);
    List<Etudiant> findByecole(String ecole);
    Long countByecole(String ecole);
    Long countBydateNaissanceGreaterThan(Date dateDebut);
}