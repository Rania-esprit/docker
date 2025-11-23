package tn.esprit.foyer.Repository;

import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import tn.esprit.foyer.entities.Bloc;

import java.util.List;

@Repository
public interface BlocRepository extends JpaRepository<Bloc, Long> {

    // Like - recherche partielle dans le nom
    List<Bloc> findBynomBlocContains(String nomBloc);
    List<Bloc> findBycapaciteBlocGreaterThan(Long capacite);
    List<Bloc> findBycapaciteBlocLessThan(Long capacite);
    List<Bloc> findBycapaciteBlocBetween(Long minCapacite, Long maxCapacite);
    List<Bloc> findByfoyerIsNull();
    List<Bloc> findByfoyerIsNotNull();
    List<Bloc> findBychambresIsNull();
    List<Bloc> findBychambresIsNotNull();
    Bloc findByNomBloc(String nomBloc);
    Long countBycapaciteBlocGreaterThan(Long capacite);
    Long countByFoyerIsNull();

    @Query("SELECT b FROM Bloc b LEFT JOIN FETCH b.foyer")
    List<Bloc> findAllBlocsWithFoyer();
    @Query("SELECT DISTINCT b FROM Bloc b LEFT JOIN FETCH b.chambres")
    List<Bloc> findAllBlocsWithChambres();
    @Query("SELECT b FROM Bloc b WHERE b.foyer.nomFoyer = :nomFoyer")
    List<Bloc> findBlocsByNomFoyer(@Param("nomFoyer") String nomFoyer);
    @Query("SELECT b, SIZE(b.chambres) FROM Bloc b")
    List<Object[]> findBlocsWithNombreChambres();
    @Query("SELECT b FROM Bloc b WHERE SIZE(b.chambres) > :nombreChambres")
    List<Bloc> findBlocsWithMoreThanXChambres(@Param("nombreChambres") int nombreChambres);
    @Query("SELECT b, (b.capaciteBloc - SIZE(b.chambres)) FROM Bloc b")
    List<Object[]> findBlocsWithCapaciteRestante();
    @Query("SELECT b FROM Bloc b WHERE b.nomBloc LIKE CONCAT(:prefix, '%')")
    List<Bloc> findBlocsByNomPrefix(@Param("prefix") String prefix);


    @Query("SELECT COUNT(c) FROM Bloc b JOIN b.chambres c WHERE b.idBloc = :idBloc")
    Long countChambresInBloc(@Param("idBloc") Long idBloc);
    @Query("SELECT COUNT(b) FROM Bloc b WHERE b.foyer.nomFoyer = :nomFoyer")
    Long countBlocsByNomFoyer(@Param("nomFoyer") String nomFoyer);
    @Query("SELECT COUNT(b) FROM Bloc b WHERE b.capaciteBloc BETWEEN :min AND :max")
    Long countBlocsByCapaciteRange(@Param("min") Long min, @Param("max") Long max);

    // ==================== @Query Methods - UPDATE ====================
    @Transactional
    @Modifying
    @Query("UPDATE Bloc b SET b.capaciteBloc = :capacite WHERE b.idBloc = :id")
    int updateCapaciteBloc(@Param("id") Long id, @Param("capacite") Long capacite);
    @Transactional
    @Modifying
    @Query("UPDATE Bloc b SET b.nomBloc = :nom WHERE b.idBloc = :id")
    int updateNomBloc(@Param("id") Long id, @Param("nom") String nom);
    @Transactional
    @Modifying
    @Query("UPDATE Bloc b SET b.foyer.idFoyer = :idFoyer WHERE b.idBloc = :idBloc")
    int assignFoyerToBloc(@Param("idBloc") Long idBloc, @Param("idFoyer") Long idFoyer);
    @Transactional
    @Modifying
    @Query("UPDATE Bloc b SET b.capaciteBloc = b.capaciteBloc * (1 + :pourcentage / 100)")
    int augmenterCapaciteTousBlocs(@Param("pourcentage") int pourcentage);


    // ==================== @Query Methods - DELETE ====================
    @Transactional
    @Modifying
    @Query("DELETE FROM Bloc b WHERE b.nomBloc = :nomBloc")
    void deleteBlocByNom(@Param("nomBloc") String nomBloc);
    @Transactional
    @Modifying
    @Query("DELETE FROM Bloc b WHERE b.foyer IS NULL")
    void deleteBlocsSansFoyer();
    @Transactional
    @Modifying
    @Query("DELETE FROM Bloc b WHERE b.capaciteBloc < :capacite")
    void deleteBlocsWithLowCapacity(@Param("capacite") Long capacite);
    @Modifying
    @Transactional
    @Query("DELETE FROM Bloc b WHERE b.foyer.nomFoyer = :nomFoyer")
    void deleteBlocsByNomFoyer(@Param("nomFoyer") String nomFoyer);

}