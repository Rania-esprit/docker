package tn.esprit.foyer.Services;

import tn.esprit.foyer.entities.Etudiant;

import java.util.List;

public interface IEtudiantService {
    Etudiant getEtudiantById(Long idetudiant);
    List<Etudiant> getAllEtudiants();
    void deleteEtudiantById(Long idetudiant);
    Etudiant saveEtudiant(Etudiant et);
    //void updateEtudiantById(Long idetudiant, Etudiant et);

}
