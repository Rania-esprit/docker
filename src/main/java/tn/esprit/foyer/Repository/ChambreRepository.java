package tn.esprit.foyer.Repository;

import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import tn.esprit.foyer.entities.Chambre;
import tn.esprit.foyer.entities.TypeChambre;

import java.util.List;

@Repository
public interface ChambreRepository extends JpaRepository<Chambre, Long> {
    List<Chambre> findBynumeroChambreGreaterThan(Long numero);
    List<Chambre> findBynumeroChambreLessThan(Long numero);
    List<Chambre> findBynumeroChambreBetween(Long min, Long max);
    List<Chambre> findByTypeC(TypeChambre typeC);
    List<Chambre> findByBlIsNull();
    List<Chambre> findByBlIsNotNull();
    List<Chambre> findByReserIsNull();
    List<Chambre> findByReserIsNotNull();
    Chambre findBynumeroChambre(Long numeroChambre);
    Long countBytypeC(TypeChambre typeC);
    Long countByReserIsNull();
    Long countByReserIsNotNull();


    @Query("SELECT c FROM Chambre c")
    List<Chambre> findAllChambres();
    @Query("SELECT c FROM Chambre c WHERE c.typeC = :type")
    List<Chambre> findByType(@Param("type") TypeChambre type);
    @Query("SELECT c FROM Chambre c WHERE c.bl.nomBloc = :nom")
    List<Chambre> findByNomBloc(@Param("nom") String nomBloc);
    @Query("SELECT COUNT(c) FROM Chambre c WHERE c.typeC = :type")
    Long countChambresByType(@Param("type") TypeChambre type);
    @Modifying
    @Transactional
    @Query("UPDATE Chambre c SET c.typeC = :type WHERE c.idChambre = :id")
    int updateTypeChambre(@Param("id") Long id, @Param("type") TypeChambre type);
    @Transactional
    @Modifying
    @Query("DELETE FROM Chambre c WHERE c.idChambre = :id")
    void deleteChambreById(@Param("id") Long id);

    @Query("SELECT c FROM Chambre c WHERE CAST(c.numeroChambre AS string) LIKE CONCAT(:prefix, '%')")
    List<Chambre> findChambresParPrefixNumero(@Param("prefix") String prefix);
    @Transactional
    @Modifying
    @Query("DELETE FROM Chambre c WHERE c.bl.nomBloc = :nomBloc")
    void deleteChambresParBloc(@Param("nomBloc") String nomBloc);

}
