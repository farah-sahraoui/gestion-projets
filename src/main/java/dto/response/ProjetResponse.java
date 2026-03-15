package dto.response;

import java.time.LocalDate;

public class ProjetResponse {
    private Long id;
    private String code;
    private String titre;
    private String description;
    private LocalDate dateDebut;
    private LocalDate dateFin;
    private Double montant;
    private String organismeNom;
    private String chefProjetNom;

    public ProjetResponse() {}
    public Long getId() { return id; } public void setId(Long id) { this.id = id; }
    public String getCode() { return code; } public void setCode(String c) { this.code = c; }
    public String getTitre() { return titre; } public void setTitre(String t) { this.titre = t; }
    public String getDescription() { return description; } public void setDescription(String d) { this.description = d; }
    public LocalDate getDateDebut() { return dateDebut; } public void setDateDebut(LocalDate d) { this.dateDebut = d; }
    public LocalDate getDateFin() { return dateFin; } public void setDateFin(LocalDate d) { this.dateFin = d; }
    public Double getMontant() { return montant; } public void setMontant(Double m) { this.montant = m; }
    public String getOrganismeNom() { return organismeNom; } public void setOrganismeNom(String o) { this.organismeNom = o; }
    public String getChefProjetNom() { return chefProjetNom; } public void setChefProjetNom(String c) { this.chefProjetNom = c; }
}
