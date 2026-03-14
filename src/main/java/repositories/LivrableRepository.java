package repositories;


import entities.Livrable;
import entities.StatutLivrable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.time.LocalDate;
import java.util.List;

@Repository
public interface LivrableRepository extends JpaRepository<Livrable, Long> {

    List<Livrable> findByPhaseId(Long phaseId);

    List<Livrable> findByStatut(StatutLivrable statut);

    List<Livrable> findByPhaseIdAndStatut(Long phaseId, StatutLivrable statut);

    List<Livrable> findByDateLivraisonAfter(LocalDate date);

    List<Livrable> findByDateLivraisonBeforeAndStatutNot(LocalDate date, StatutLivrable statut);
}