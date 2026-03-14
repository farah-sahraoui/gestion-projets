package repositories;


import entities.Employe;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Repository
public interface EmployeRepository extends JpaRepository<Employe, Long> {

    Optional<Employe> findByMatricule(String matricule);
    Optional<Employe> findByLogin(String login);
    Optional<Employe> findByEmail(String email);

    boolean existsByMatricule(String matricule);
    boolean existsByLogin(String login);
    boolean existsByEmail(String email);

    List<Employe> findByNomContainingIgnoreCaseOrPrenomContainingIgnoreCase(String nom, String prenom);

    List<Employe> findByActifTrue();
    List<Employe> findByActifFalse();

    List<Employe> findByProfilId(Long profilId);

    @Query("SELECT e FROM Employe e WHERE e.actif = true AND e.id NOT IN " +
            "(SELECT a.employe.id FROM Affectation a WHERE " +
            "(a.dateDebut BETWEEN :dateDebut AND :dateFin) OR " +
            "(a.dateFin BETWEEN :dateDebut AND :dateFin) OR " +
            "(:dateDebut BETWEEN a.dateDebut AND a.dateFin))")
    List<Employe> findDisponibles(@Param("dateDebut") LocalDate dateDebut,
                                  @Param("dateFin") LocalDate dateFin);
}
