package entities;


import jakarta.persistence.*;
import lombok.*;
import java.util.List;

@Entity
@Table(name = "organismes")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Organisme {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true, length = 50)
    private String code;

    @Column(nullable = false, length = 200)
    private String nom;

    @Column(length = 500)
    private String adresse;

    @Column(length = 20)
    private String telephone;

    @Column(length = 100)
    private String email;

    @Column(length = 100)
    private String contactPrincipal;

    @OneToMany(mappedBy = "organisme", cascade = CascadeType.ALL)
    private List<Projet> projets;
}
