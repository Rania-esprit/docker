package tn.esprit.foyer.Services.Implements;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import tn.esprit.foyer.Repository.FoyerRepository;
import tn.esprit.foyer.Repository.UniversiteRepository;
import tn.esprit.foyer.Services.IfoyerService;
import tn.esprit.foyer.entities.Foyer;
import tn.esprit.foyer.entities.Universite;

import java.util.List;

@Service
public class FoyerService implements IfoyerService {
    private final FoyerRepository foyerRepository;
        private final UniversiteRepository universiteRepository;

        @Autowired
        public FoyerService(FoyerRepository foyerRepository,
                            UniversiteRepository universiteRepository) {
            this.foyerRepository = foyerRepository;
            this.universiteRepository = universiteRepository;
        }

        @Override
    public Foyer saveFoyer(Foyer foyer) {
        return foyerRepository.save(foyer);
    }

    @Override
    public List<Foyer> getAllFoyers() {
        return foyerRepository.findAll();
    }

    @Override
    public Foyer getFoyerById(Long idfoyer) {
        return foyerRepository.findById(idfoyer).orElse(null);
    }

    @Override
    public void deleteFoyer(Long id) {
        foyerRepository.deleteById(id);
    }

    // Méthodes de recherche personnalisées

    public List<Foyer> getFoyersByNom(String nomFoyer) {
        return foyerRepository.findBynomFoyerContains(nomFoyer);
    }

    public List<Foyer> getFoyersWithCapacityGreaterThan(Long capacite) {
        return foyerRepository.findBycapaciteFoyerGreaterThan(capacite);
    }

    public List<Foyer> getFoyersWithCapacityLessThan(Long capacite) {
        return foyerRepository.findBycapaciteFoyerLessThan(capacite);
    }

    public List<Foyer> getFoyersWithCapacityBetween(Long minCapacite, Long maxCapacite) {
        return foyerRepository.findBycapaciteFoyerBetween(minCapacite, maxCapacite);
    }

    public List<Foyer> getFoyersSansUniversite() {
        return foyerRepository.findByuniversiteIsNull();
    }

    public List<Foyer> getFoyersAvecUniversite() {
        return foyerRepository.findByuniversiteIsNotNull();
    }

    public Foyer getFoyerByNomExact(String nomFoyer) {
        return foyerRepository.findBynomFoyer(nomFoyer);
    }

    public Long countFoyersWithHighCapacity(Long capacite) {
        return foyerRepository.countBycapaciteFoyerGreaterThan(capacite);
    }

    @Override
    public Foyer affecterFoyerAUniversite(Long idFoyer, Long idUniversite) {
        // Récupérer le foyer
        Foyer foyer = foyerRepository.findById(idFoyer).get();
        // Récupérer l'université
        Universite universite = universiteRepository.findById(idUniversite).get();
        foyer.setUniversite(universite);
        foyerRepository.save(foyer);
        return foyer;
    }
    @Override
    public Foyer desaffecterFoyerAUniversite(Long idFoyer) {
        // Récupérer le foyer
        Foyer foyer = foyerRepository.findById(idFoyer).get();
        foyer.setUniversite(null);
        foyerRepository.save(foyer);
        return foyer;
    }
    @Override
    public List<Foyer> affecterCapaciteAFoyer(List<Long> idFoyers) {
        List<Foyer> foyers = foyerRepository.findAllById(idFoyers);
        foyers.forEach(foyer -> {
            long capaciteTotale = foyer.getBlocs().stream()
                    .mapToLong(bloc -> bloc.getCapaciteBloc())
                    .sum();
            foyer.setCapaciteFoyer(capaciteTotale);
        });
        return foyerRepository.saveAll(foyers);
    }

}