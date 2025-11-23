package tn.esprit.foyer.Services.Implements;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import tn.esprit.foyer.Repository.BlocRepository;
import tn.esprit.foyer.Repository.FoyerRepository;
import tn.esprit.foyer.Services.IBlocService;
import tn.esprit.foyer.entities.Bloc;
import tn.esprit.foyer.entities.Foyer;

import java.util.List;

@Service
public class BlocService implements IBlocService {

    private BlocRepository blocRepository;
private FoyerRepository foyerRepository;
    @Autowired
    public void setBlocRepository(BlocRepository blocRepository,FoyerRepository foyerRepository) {
        this.blocRepository = blocRepository;
        this.foyerRepository = foyerRepository;
    }

    // Méthodes CRUD de base

    @Override
    public Bloc saveBloc(Bloc bloc) {
        return blocRepository.save(bloc);
    }

    @Override
    public List<Bloc> getAllBlocs() {
        return blocRepository.findAll();
    }

    @Override
    public Bloc getBlocById(Long idBloc) {
        return blocRepository.findById(idBloc).orElse(null);
    }

    @Override
    public void deleteBloc(Long idBloc) {
        blocRepository.deleteById(idBloc);
    }

    // Méthodes de recherche personnalisées

    @Override
    public List<Bloc> getBlocsByNom(String nomBloc) {
        return blocRepository.findBynomBlocContains(nomBloc);
    }

    @Override
    public List<Bloc> getBlocsWithCapacityGreaterThan(Long capacite) {
        return blocRepository.findBycapaciteBlocGreaterThan(capacite);
    }

    @Override
    public List<Bloc> getBlocsWithCapacityLessThan(Long capacite) {
        return blocRepository.findBycapaciteBlocLessThan(capacite);
    }

    @Override
    public List<Bloc> getBlocsWithCapacityBetween(Long minCapacite, Long maxCapacite) {
        return blocRepository.findBycapaciteBlocBetween(minCapacite, maxCapacite);
    }

    @Override
    public List<Bloc> getBlocsSansFoyer() {
        return blocRepository.findByfoyerIsNull();
    }

    @Override
    public List<Bloc> getBlocsAvecFoyer() {
        return blocRepository.findByfoyerIsNotNull();
    }

    @Override
    public List<Bloc> getBlocsSansChambres() {
        return blocRepository.findBychambresIsNull();
    }

    @Override
    public List<Bloc> getBlocsAvecChambres() {
        return blocRepository.findBychambresIsNotNull();
    }

    @Override
    public Bloc getBlocByNomExact(String nomBloc) {
        return blocRepository.findByNomBloc(nomBloc);
    }

    @Override
    public Long countBlocsWithHighCapacity(Long capacite) {
        return blocRepository.countBycapaciteBlocGreaterThan(capacite);
    }

    @Override

    public Long countBlocsSansFoyer() {
        return blocRepository.countByFoyerIsNull();
    }
    public List<Bloc> affecterBlocsAFoyer(List<Long> idBloc, Long idFoyer) {
        // Récupérer le foyer
        Foyer foyer = foyerRepository.findById(idFoyer).get();
        // Récupérer tous les blocs
        List<Bloc> blocs = blocRepository.findAllById(idBloc);
        // Affecter le foyer à chaque bloc
        blocs.forEach(bloc -> bloc.setFoyer(foyer));
        // Sauvegarder tous les blocs
        return blocRepository.saveAll(blocs);
    }
}