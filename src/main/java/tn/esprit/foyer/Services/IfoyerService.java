package tn.esprit.foyer.Services;

import tn.esprit.foyer.entities.Foyer;

import java.util.List;

public interface IfoyerService {
    Foyer saveFoyer(Foyer foyer);
    List<Foyer> getAllFoyers();
    Foyer getFoyerById(Long idfoyer);
    void deleteFoyer(Long idfoyer);
    Foyer affecterFoyerAUniversite(Long idFoyer, Long idUniversite);

    Foyer desaffecterFoyerAUniversite(Long idFoyer);

    List<Foyer> affecterCapaciteAFoyer(List<Long> idFoyers);
}
