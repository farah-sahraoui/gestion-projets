package entities;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;
import java.util.List;

@Entity
@Table(name = "phases")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Phase {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 200)
    private String titre;

    @Column(length = 1000)
    private String description;

    @Column(nullable = false)
    private LocalDate dateDebut;

    @Column(nullable = false)
    private LocalDate dateFin;

    private Double montant;

    @Enumerated(EnumType.STRING)
    private StatutPhase statut = StatutPhase.PLANIFIEE;

    private Boolean facturee = false;

    private Boolean payee = false;

    @ManyToOne
    @JoinColumn(name = "projet_id", nullable = false)
    private Projet projet;

    @OneToMany(mappedBy = "phase", cascade = CascadeType.ALL)
    private List<Livrable> livrables;

    @OneToMany(mappedBy = "phase", cascade = CascadeType.ALL)
    private List<Affectation> affectations;

    @OneToOne(mappedBy = "phase")
    private Facture facture;
}