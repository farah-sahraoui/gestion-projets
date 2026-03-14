package repositories;


import entities.Projet;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Repository
public interface ProjetRepository extends JpaRepository<Projet, Long> {
    Optional<Projet> findByCode(String code);
    boolean existsByCode(String code);
    List<Projet> findByOrganismeId(Long organismeId);
    List<Projet> findByChefProjetId(Long chefProjetId);

    List<Projet> findByDateDebutBetween(LocalDate debut, LocalDate fin);
    List<Projet> findByDateFinBetween(LocalDate debut, LocalDate fin);

    @Query("SELECT p FROM Projet p WHERE CURRENT_DATE BETWEEN p.dateDebut AND p.dateFin")
    List<Projet> findProjetsEnCours();

    @Query("SELECT p FROM Projet p WHERE p.dateFin < CURRENT_DATE")
    List<Projet> findProjetsTermines();

    List<Projet> findByTitreContainingIgnoreCase(String titre);

    @Query("SELECT p FROM Projet p WHERE " +
            "(:titre IS NULL OR LOWER(p.titre) LIKE LOWER(CONCAT('%', :titre, '%'))) AND " +
            "(:code IS NULL OR LOWER(p.code) LIKE LOWER(CONCAT('%', :code, '%'))) AND " +
            "(:organismeId IS NULL OR p.organisme.id = :organismeId)")
    List<Projet> rechercheAvancee(@Param("titre") String titre,
                                  @Param("code") String code,
                                  @Param("organismeId") Long organismeId);
}