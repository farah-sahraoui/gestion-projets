package repositories;


import entities.Affectation;
import entities.AffectationId;
import entities.Employe;
import entities.Phase;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Repository
public interface AffectationRepository extends JpaRepository<Affectation, AffectationId> {

    List<Affectation> findByPhaseId(Long phaseId);

    List<Affectation> findByEmployeId(Long employeId);

    Optional<Affectation> findByPhaseIdAndEmployeId(Long phaseId, Long employeId);

    boolean existsByPhaseIdAndEmployeId(Long phaseId, Long employeId);

    void deleteByPhaseIdAndEmployeId(Long phaseId, Long employeId);

    @Query("SELECT a.phase FROM Affectation a WHERE a.employe.id = :employeId")
    List<Phase> findPhasesByEmployeId(@Param("employeId") Long employeId);

    @Query("SELECT a.employe FROM Affectation a WHERE a.phase.id = :phaseId")
    List<Employe> findEmployesByPhaseId(@Param("phaseId") Long phaseId);

    @Query("SELECT COUNT(a) > 0 FROM Affectation a WHERE " +
            "a.employe.id = :employeId AND " +
            "((a.dateDebut BETWEEN :debut AND :fin) OR " +
            "(a.dateFin BETWEEN :debut AND :fin) OR " +
            "(:debut BETWEEN a.dateDebut AND a.dateFin))")
    boolean existsEmployeNonDisponible(@Param("employeId") Long employeId,
                                       @Param("debut") LocalDate debut,
                                       @Param("fin") LocalDate fin);

    @Query("SELECT COUNT(a) > 0 FROM Affectation a WHERE " +
            "a.phase.id = :phaseId AND a.id.employeId = :employeId AND " +
            "(a.dateDebut < :phaseDebut OR a.dateFin > :phaseFin)")
    boolean existsDatesHorsPhase(@Param("phaseId") Long phaseId,
                                 @Param("employeId") Long employeId,
                                 @Param("phaseDebut") LocalDate phaseDebut,
                                 @Param("phaseFin") LocalDate phaseFin);
}
