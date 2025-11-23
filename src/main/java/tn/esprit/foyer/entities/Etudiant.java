package tn.esprit.foyer.entities;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import java.util.Date;
import java.util.List;

@Entity
public class Etudiant {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long idEtudiant;

    private String nomET;
    private String prenomET;
    private long cin;
    private String ecole;
    private Date dateNaissance;

    @ManyToMany(mappedBy = "etudiants",cascade = CascadeType.REMOVE)
    @JsonIgnore
    @JsonManagedReference
    private List<Reservation> res;

    // Constructeur par défaut
    public Etudiant() {
    }

    // Constructeur avec paramètres
    public Etudiant(long idEtudiant, String nomET, String prenomET, long cin, String ecole, Date dateNaissance, List<Reservation> res) {
        this.idEtudiant = idEtudiant;
        this.nomET = nomET;
        this.prenomET = prenomET;
        this.cin = cin;
        this.ecole = ecole;
        this.dateNaissance = dateNaissance;
        this.res = res;
    }

    // Getters et Setters

    public long getIdEtudiant() {
        return idEtudiant;
    }

    public void setIdEtudiant(long idEtudiant) {
        this.idEtudiant = idEtudiant;
    }

    public String getNomET() {
        return nomET;
    }

    public void setNomET(String nomET) {
        this.nomET = nomET;
    }

    public String getPrenomET() {
        return prenomET;
    }

    public void setPrenomET(String prenomET) {
        this.prenomET = prenomET;
    }

    public long getCin() {
        return cin;
    }

    public void setCin(long cin) {
        this.cin = cin;
    }

    public String getEcole() {
        return ecole;
    }

    public void setEcole(String ecole) {
        this.ecole = ecole;
    }

    public Date getDateNaissance() {
        return dateNaissance;
    }

    public void setDateNaissance(Date dateNaissance) {
        this.dateNaissance = dateNaissance;
    }

    public List<Reservation> getRes() {
        return res;
    }

    public void setRes(List<Reservation> res) {
        this.res = res;
    }
}
