package tn.esprit.foyer.Services.Implements;

import org.springframework.stereotype.Service;
import tn.esprit.foyer.Repository.EtudiantRepository;
import tn.esprit.foyer.Services.IEtudiantService;
import tn.esprit.foyer.entities.Etudiant;

import java.util.Date;
import java.util.List;

@Service
public class EtudiantService implements IEtudiantService {

    private final EtudiantRepository etudiantRepository;

    // Constructeur explicite pour l'injection
    public EtudiantService(EtudiantRepository etudiantRepository) {
        this.etudiantRepository = etudiantRepository;
    }

    @Override
    public Etudiant getEtudiantById(Long idetudiant) {
        return etudiantRepository.findById(idetudiant).orElse(null);
    }

    @Override
    public List<Etudiant> getAllEtudiants() {
        return etudiantRepository.findAll();
    }

    @Override
    public void deleteEtudiantById(Long idetudiant) {
        etudiantRepository.deleteById(idetudiant);
    }

    @Override
    public Etudiant saveEtudiant(Etudiant et) {
        return etudiantRepository.save(et);
    }

    // Méthodes de recherche personnalisées

    public List<Etudiant> getEtudiantsByNom(String nomET) {
        return etudiantRepository.findBynomETContains(nomET);
    }

    public List<Etudiant> getEtudiantsByPrenom(String prenomET) {
        return etudiantRepository.findByprenomETContains(prenomET);
    }

    public List<Etudiant> getEtudiantsByEcolePartiel(String ecole) {
        return etudiantRepository.findByecoleContains(ecole);
    }

    public List<Etudiant> getEtudiantsNeesApres(Date dateDebut) {
        return etudiantRepository.findBydateNaissanceGreaterThan(dateDebut);
    }

    public List<Etudiant> getEtudiantsNeesAvant(Date dateFin) {
        return etudiantRepository.findBydateNaissanceLessThan(dateFin);
    }

    public List<Etudiant> getEtudiantsNeesEntre(Date dateDebut, Date dateFin) {
        return etudiantRepository.findBydateNaissanceBetween(dateDebut, dateFin);
    }

    public List<Etudiant> getEtudiantsSansEcole() {
        return etudiantRepository.findByecoleIsNull();
    }

    public List<Etudiant> getEtudiantsAvecEcole() {
        return etudiantRepository.findByecoleIsNotNull();
    }

    public Etudiant getEtudiantByNomExact(String nomET) {
        return etudiantRepository.findBynomET(nomET);
    }

    public Etudiant getEtudiantByCin(long cin) {
        return etudiantRepository.findBycin(cin);
    }

    public List<Etudiant> getEtudiantsByEcoleExact(String ecole) {
        return etudiantRepository.findByecole(ecole);
    }

    public Long countEtudiantsByEcole(String ecole) {
        return etudiantRepository.countByecole(ecole);
    }

    public Long countEtudiantsNeesApres(Date dateDebut) {
        return etudiantRepository.countBydateNaissanceGreaterThan(dateDebut);
    }
}