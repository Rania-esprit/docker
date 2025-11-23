package tn.esprit.foyer.Services;

import tn.esprit.foyer.entities.Chambre;
import tn.esprit.foyer.entities.TypeChambre;

import java.util.List;

public interface IChambreService {

    // Méthodes CRUD de base
    Chambre saveChambre(Chambre chambre);
    void deleteChambre(Long idChambre);
    Chambre getChambreById(Long id);
    List<Chambre> getAllChambre();
    Chambre updateChambre(Long idChambre, Chambre chambre);

    // Méthodes de recherche personnalisées

    // GreaterThan - numéro de chambre supérieur à
    List<Chambre> getChambresWithNumeroGreaterThan(Long numero);

    // LessThan - numéro de chambre inférieur à
    List<Chambre> getChambresWithNumeroLessThan(Long numero);

    // Between - numéro de chambre entre deux valeurs
    List<Chambre> getChambresWithNumeroBetween(Long min, Long max);

    // Exact match - recherche par type de chambre
    List<Chambre> getChambresByType(TypeChambre typeC);

    // IsNull - chambres sans bloc assigné
    List<Chambre> getChambresSansBloc();

    // IsNotNull - chambres avec bloc assigné
    List<Chambre> getChambresAvecBloc();

    // IsNull - chambres libres (sans réservations)
    List<Chambre> getChambresLibres();

    // IsNotNull - chambres occupées (avec réservations)
    List<Chambre> getChambresOccupees();

    // Exact match - recherche par numéro exact
    Chambre getChambreByNumeroExact(Long numeroChambre);

    // Count - compter les chambres par type
    Long countChambresByType(TypeChambre typeC);

    // Count - compter les chambres libres
    Long countChambresLibres();

    // Count - compter les chambres occupées
    Long countChambresOccupees();

    ////afecttation de classe à un autre
    Chambre affectatierChambreABloc(Long numeroChambre, Long idBloc);

    //desaffectation
    Chambre desaffecterChambreDuBloc(Long numeroChambre);

    List<Chambre> affecterChambreABloc(List<Long> idChambres, Long idBloc);

    List<Chambre> affecterTypeAChambre(List<Long> idChambres, TypeChambre type);
}