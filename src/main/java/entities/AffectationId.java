package entities;


import jakarta.persistence.*;
import lombok.*;
import java.io.Serializable;

@Embeddable
@Data
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode
public class AffectationId implements Serializable {

    @Column(name = "employe_id")
    private Long employeId;

    @Column(name = "phase_id")
    private Long phaseId;
}