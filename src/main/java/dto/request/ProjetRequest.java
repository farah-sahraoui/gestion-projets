package dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.time.LocalDate;

public class ProjetRequest {
    @NotBlank private String code;
    @NotBlank private String titre;
    private String description;
    @NotNull private LocalDate dateDebut;
    @NotNull private LocalDate dateFin;
    private Double montant;
    @NotNull private Long organismeId;
    private Long chefProjetId;

    public String getCode() { return code; } public void setCode(String c) { this.code = c; }
    public String getTitre() { return titre; } public void setTitre(String t) { this.titre = t; }
    public String getDescription() { return description; } public void setDescription(String d) { this.description = d; }
    public LocalDate getDateDebut() { return dateDebut; } public void setDateDebut(LocalDate d) { this.dateDebut = d; }
    public LocalDate getDateFin() { return dateFin; } public void setDateFin(LocalDate d) { this.dateFin = d; }
    public Double getMontant() { return montant; } public void setMontant(Double m) { this.montant = m; }
    public Long getOrganismeId() { return organismeId; } public void setOrganismeId(Long o) { this.organismeId = o; }
    public Long getChefProjetId() { return chefProjetId; } public void setChefProjetId(Long c) { this.chefProjetId = c; }
}
