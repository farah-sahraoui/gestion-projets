package entities;


import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;

@Entity
@Table(name = "factures")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Facture {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true, length = 50)
    private String numeroFacture;

    private LocalDate dateEmission = LocalDate.now();

    private LocalDate dateEcheance;

    private Double montant;

    private Boolean payee = false;

    private LocalDate datePaiement;

    @OneToOne
    @JoinColumn(name = "phase_id", unique = true)
    private Phase phase;
}
