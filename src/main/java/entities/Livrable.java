package entities;


import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;

@Entity
@Table(name = "livrables")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Livrable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 200)
    private String titre;

    @Column(length = 1000)
    private String description;

    private LocalDate dateLivraison;

    private String cheminFichier;

    @Enumerated(EnumType.STRING)
    private StatutLivrable statut = StatutLivrable.EN_ATTENTE;

    @ManyToOne
    @JoinColumn(name = "phase_id", nullable = false)
    private Phase phase;
}