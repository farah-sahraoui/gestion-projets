package repositories;

import entities.Organisme;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface OrganismeRepository extends JpaRepository<Organisme, Long> {
    Optional<Organisme> findByCode(String code);
    boolean existsByCode(String code);
}
