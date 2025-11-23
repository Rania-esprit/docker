package tn.esprit.foyer.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import tn.esprit.foyer.entities.Universite;

import java.util.List;

@Repository
public interface UniversiteRepository extends JpaRepository<Universite,Long> {

    List<Universite> findByNomUniversiteContains(String nomUniversite);
    List<Universite> findByAdresseContains(String ville);

}
