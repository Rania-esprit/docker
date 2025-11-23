package tn.esprit.foyer.entities;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import java.util.List;

@Entity
@Table(name = "chambre")
public class Chambre {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_chambre")
    private Long idChambre;

    @Column(name = "numero_chambre")
    private Long numeroChambre;

    @Enumerated(EnumType.STRING)
    @Column(name = "typec")
    private TypeChambre typeC;

    @ManyToOne
    @JoinColumn(name = "bl_id_bloc", nullable = true)
    @JsonIgnore
    private Bloc bl;

    @OneToMany(mappedBy = "chambre")
    @JsonIgnore
    private List<Reservation> reser;

    // Constructeurs
    public Chambre() {
    }

    public Chambre(Long idChambre, Long numeroChambre, TypeChambre typeC, Bloc bl, List<Reservation> reser) {
        this.idChambre = idChambre;
        this.numeroChambre = numeroChambre;
        this.typeC = typeC;
        this.bl = bl;
        this.reser = reser;
    }

    // Getters
    public Long getIdChambre() {
        return idChambre;
    }

    public Long getNumeroChambre() {
        return numeroChambre;
    }

    public TypeChambre getTypeC() {
        return typeC;
    }

    public Bloc getBl() {
        return bl;
    }

    public List<Reservation> getReser() {
        return reser;
    }

    // Setters
    public void setIdChambre(Long idChambre) {
        this.idChambre = idChambre;
    }

    public void setNumeroChambre(Long numeroChambre) {
        this.numeroChambre = numeroChambre;
    }

    public void setTypeC(TypeChambre typeC) {
        this.typeC = typeC;
    }

    public void setBl(Bloc bl) {
        this.bl = bl;
    }

    public void setReser(List<Reservation> reser) {
        this.reser = reser;
    }

    @Override
    public String toString() {
        return "Chambre{" +
                "idChambre=" + idChambre +
                ", numeroChambre=" + numeroChambre +
                ", typeC=" + typeC +
                '}';
    }
}