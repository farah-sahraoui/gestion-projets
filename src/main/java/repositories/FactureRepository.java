package repositories;

import entities.Facture;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Repository
public interface FactureRepository extends JpaRepository<Facture, Long> {

    Optional<Facture> findByNumeroFacture(String numeroFacture);

    boolean existsByNumeroFacture(String numeroFacture);

    List<Facture> findByPayeeTrue();
    List<Facture> findByPayeeFalse();

    Optional<Facture> findByPhaseId(Long phaseId);

    @Query("SELECT f FROM Facture f WHERE f.dateEcheance < CURRENT_DATE AND f.payee = false")
    List<Facture> findFacturesEchuesNonPayees();

    List<Facture> findByDateEmissionBetween(LocalDate debut, LocalDate fin);

    List<Facture> findByDatePaiementBetween(LocalDate debut, LocalDate fin);
}
