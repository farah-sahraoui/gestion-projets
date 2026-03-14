package repositories;


import entities.Phase;
import entities.StatutPhase;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.time.LocalDate;
import java.util.List;

@Repository
public interface PhaseRepository extends JpaRepository<Phase, Long> {

    List<Phase> findByProjetId(Long projetId);

    List<Phase> findByStatut(StatutPhase statut);

    List<Phase> findByProjetIdAndStatut(Long projetId, StatutPhase statut);

    @Query("SELECT p FROM Phase p WHERE p.statut = 'TERMINEE' AND p.facturee = false")
    List<Phase> findPhasesTermineesNonFacturees();

    @Query("SELECT p FROM Phase p WHERE p.facturee = true AND p.payee = false")
    List<Phase> findPhasesFactureesNonPayees();

    List<Phase> findByDateDebutBetween(LocalDate debut, LocalDate fin);

    @Query("SELECT COUNT(p) > 0 FROM Phase p WHERE p.projet.id = :projetId AND " +
            "p.id != :phaseId AND " +
            "((p.dateDebut BETWEEN :debut AND :fin) OR " +
            "(p.dateFin BETWEEN :debut AND :fin) OR " +
            "(:debut BETWEEN p.dateDebut AND p.dateFin))")
    boolean existsChevauchement(@Param("projetId") Long projetId,
                                @Param("phaseId") Long phaseId,
                                @Param("debut") LocalDate debut,
                                @Param("fin") LocalDate fin);

    @Query("SELECT COALESCE(SUM(p.montant), 0) FROM Phase p WHERE p.projet.id = :projetId")
    Double sumMontantByProjetId(@Param("projetId") Long projetId);
}