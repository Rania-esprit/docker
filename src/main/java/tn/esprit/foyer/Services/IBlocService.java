package tn.esprit.foyer.Services;

import tn.esprit.foyer.entities.Bloc;

import java.util.List;

public interface IBlocService {

    // Méthodes CRUD de base
    Bloc saveBloc(Bloc bloc);
    List<Bloc> getAllBlocs();
    Bloc getBlocById(Long idBloc);
    void deleteBloc(Long idBloc);

    // Méthodes de recherche personnalisées
    List<Bloc> getBlocsByNom(String nomBloc);
    List<Bloc> getBlocsWithCapacityGreaterThan(Long capacite);
    List<Bloc> getBlocsWithCapacityLessThan(Long capacite);
    List<Bloc> getBlocsWithCapacityBetween(Long minCapacite, Long maxCapacite);
    List<Bloc> getBlocsSansFoyer();
    List<Bloc> getBlocsAvecFoyer();
    List<Bloc> getBlocsSansChambres();
    List<Bloc> getBlocsAvecChambres();
    Bloc getBlocByNomExact(String nomBloc);
    Long countBlocsWithHighCapacity(Long capacite);
    Long countBlocsSansFoyer();
    List<Bloc> affecterBlocsAFoyer(List<Long> idBloc, Long idFoyer);
}