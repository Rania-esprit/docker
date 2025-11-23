package tn.esprit.foyer.Services.Implements;

import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;
import tn.esprit.foyer.Repository.BlocRepository;
import tn.esprit.foyer.Repository.ChambreRepository;
import tn.esprit.foyer.Services.IChambreService;
import tn.esprit.foyer.entities.Bloc;
import tn.esprit.foyer.entities.Chambre;
import tn.esprit.foyer.entities.TypeChambre;

import java.util.List;

@Service
public class ChambreService implements IChambreService {

    private final ChambreRepository chambreRepository;
    private final BlocRepository blocRepository;

    public ChambreService(ChambreRepository chambreRepository, BlocRepository blocRepository) {
        this.chambreRepository = chambreRepository;
        this.blocRepository = blocRepository;
    }

    // Méthodes CRUD de base

    @Override
    public Chambre saveChambre(Chambre chambre) {
        return chambreRepository.save(chambre);
    }

    @Override
    public void deleteChambre(Long idChambre) {
        chambreRepository.deleteById(idChambre);
    }

    @Override
    public Chambre getChambreById(Long idchambre) {
        return chambreRepository.findById(idchambre).orElse(null);
    }

    @Override
    public List<Chambre> getAllChambre() {
        return chambreRepository.findAll();
    }

    @Override
    @Transactional
    public Chambre updateChambre(Long idChambre, Chambre chambre) {
        Chambre existingChambre = chambreRepository.findById(idChambre)
                .orElseThrow(() -> new RuntimeException("Chambre introuvable avec l'ID: " + idChambre));

        existingChambre.setNumeroChambre(chambre.getNumeroChambre());
        existingChambre.setTypeC(chambre.getTypeC());

        return chambreRepository.save(existingChambre);
    }

    // Méthodes de recherche personnalisées

    @Override
    public List<Chambre> getChambresWithNumeroGreaterThan(Long numero) {
        return chambreRepository.findBynumeroChambreGreaterThan(numero);
    }

    @Override
    public List<Chambre> getChambresWithNumeroLessThan(Long numero) {
        return chambreRepository.findBynumeroChambreLessThan(numero);
    }

    @Override
    public List<Chambre> getChambresWithNumeroBetween(Long min, Long max) {
        return chambreRepository.findBynumeroChambreBetween(min, max);
    }

    @Override
    public List<Chambre> getChambresByType(TypeChambre typeC) {
        return chambreRepository.findByTypeC(typeC);
    }

    @Override
    public List<Chambre> getChambresSansBloc() {
        return chambreRepository.findByBlIsNull();
    }

    @Override
    public List<Chambre> getChambresAvecBloc() {
        return chambreRepository.findByBlIsNotNull();
    }

    @Override
    public List<Chambre> getChambresLibres() {
        return chambreRepository.findByReserIsNull();
    }

    @Override
    public List<Chambre> getChambresOccupees() {
        return chambreRepository.findByReserIsNotNull();
    }

    @Override
    public Chambre getChambreByNumeroExact(Long numeroChambre) {
        return chambreRepository.findBynumeroChambre(numeroChambre);
    }

    @Override
    public Long countChambresByType(TypeChambre typeC) {
        return chambreRepository.countBytypeC(typeC);
    }

    @Override
    public Long countChambresLibres() {
        return chambreRepository.countByReserIsNull();
    }

    @Override
    public Long countChambresOccupees() {
        return chambreRepository.countByReserIsNotNull();
    }
////afecttation de classe à un autre
@Override
public Chambre affectatierChambreABloc(Long numeroChambre, Long idBloc) {
        Chambre chambre = chambreRepository.findBynumeroChambre(numeroChambre);
        Bloc bloc = blocRepository.findById(idBloc).get();
        chambre.setBl(bloc);
        chambreRepository.save(chambre);
        return chambre;
    }

    //desaffectation
    @Override
    public Chambre desaffecterChambreDuBloc(Long numeroChambre){
        Chambre chambre= chambreRepository.findBynumeroChambre(numeroChambre);
        chambre.setBl(null);
        return chambreRepository.save(chambre);
    }
@Override
public List<Chambre> affecterChambreABloc(List<Long> idChambres, Long idBloc) {
        // Récupérer le bloc
        Bloc bloc = blocRepository.findById(idBloc).get();
        // Récupérer toutes les chambres par leurs IDs
        List<Chambre> chambres = chambreRepository.findAllById(idChambres);
        // Affecter le bloc à chaque chambre
        chambres.forEach(chambre -> chambre.setBl(bloc));
        // Sauvegarder toutes les chambres
        return chambreRepository.saveAll(chambres);
    }
    @Override
    public List<Chambre> affecterTypeAChambre(List<Long> idChambres, TypeChambre type) {
        List<Chambre> chambres = chambreRepository.findAllById(idChambres);
        chambres.forEach(chambre -> chambre.setTypeC(type));
        return chambreRepository.saveAll(chambres);
    }

}

