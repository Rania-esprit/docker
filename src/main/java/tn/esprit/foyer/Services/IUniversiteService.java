package tn.esprit.foyer.Services;

import tn.esprit.foyer.entities.Etudiant;
import tn.esprit.foyer.entities.Universite;
import java.util.List;

public interface IUniversiteService {
    Universite saveUniversite(Universite universite);
    List<Universite> getAllUniversites();
    Universite getUniversiteById(Long idUniversite);
  // Universite updateUniversite(Universite newUniversite , Long idUniversite);
    void deleteUniversite(Long idUniversite);
}
