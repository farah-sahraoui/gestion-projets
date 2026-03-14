package entities;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;

@Entity
@Table(name = "affectations")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Affectation {

    @EmbeddedId
    private AffectationId id;

    @ManyToOne
    @MapsId("employeId")
    @JoinColumn(name = "employe_id")
    private Employe employe;

    @ManyToOne
    @MapsId("phaseId")
    @JoinColumn(name = "phase_id")
    private Phase phase;

    private LocalDate dateDebut;

    private LocalDate dateFin;

    private Integer chargePrevue; // en heures/jours

    private String role;
}
