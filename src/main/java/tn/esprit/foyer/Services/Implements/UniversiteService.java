package tn.esprit.foyer.Services.Implements;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import tn.esprit.foyer.Repository.UniversiteRepository;
import tn.esprit.foyer.Services.IUniversiteService;
import tn.esprit.foyer.entities.Universite;

import java.util.List;

import static org.springframework.data.jpa.domain.AbstractPersistable_.id;

@Service
public class UniversiteService implements IUniversiteService {

    private UniversiteRepository universiteRepository;

    // Injection par mutateur
    @Autowired
    public void setUniversiteRepository(UniversiteRepository universiteRepository) {
        this.universiteRepository = universiteRepository;
    }

    @Override
    public Universite saveUniversite(Universite universite) {
        return universiteRepository.save(universite);
    }

    @Override
    public List<Universite> getAllUniversites() {
        return universiteRepository.findAll();
    }

    @Override
    public Universite getUniversiteById(Long idUniversite) {
        return universiteRepository.findById(idUniversite).orElse(null);
    }

    @Override
    public void deleteUniversite(Long idUniversite) {
        universiteRepository.deleteById(idUniversite);
    }

    public List<Universite> getUniversitesByNom(String nomUniversite) {
        return  universiteRepository.findByNomUniversiteContains(nomUniversite);
    }
    public List<Universite> getUniversitesByAdresse(String ville) {
        return  universiteRepository.findByAdresseContains(ville);
    }


}
