package tn.esprit.foyer.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import tn.esprit.foyer.entities.Foyer;

import java.util.List;

@Repository
public interface FoyerRepository extends JpaRepository<Foyer, Long> {

    // Like recherche partielle dans le nom
    List<Foyer> findBynomFoyerContains(String nomFoyer);
    List<Foyer> findBycapaciteFoyerGreaterThan(Long capacite);
    List<Foyer> findBycapaciteFoyerLessThan(Long capacite);
    List<Foyer> findBycapaciteFoyerBetween(Long minCapacite, Long maxCapacite);
    List<Foyer> findByuniversiteIsNull();
    List<Foyer> findByuniversiteIsNotNull();
    Foyer findBynomFoyer(String nomFoyer);
    Long countBycapaciteFoyerGreaterThan(Long capacite);
}