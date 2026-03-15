package dto.response;

import java.time.LocalDate;

public class PhaseResponse {
    private Long id;
    private String titre;
    private String description;
    private LocalDate dateDebut;
    private LocalDate dateFin;
    private Double montant;
    private String statut;
    private Boolean facturee;
    private Boolean payee;
    private String projetTitre;

    public PhaseResponse() {}
    public Long getId() { return id; } public void setId(Long id) { this.id = id; }
    public String getTitre() { return titre; } public void setTitre(String t) { this.titre = t; }
    public String getDescription() { return description; } public void setDescription(String d) { this.description = d; }
    public LocalDate getDateDebut() { return dateDebut; } public void setDateDebut(LocalDate d) { this.dateDebut = d; }
    public LocalDate getDateFin() { return dateFin; } public void setDateFin(LocalDate d) { this.dateFin = d; }
    public Double getMontant() { return montant; } public void setMontant(Double m) { this.montant = m; }
    public String getStatut() { return statut; } public void setStatut(String s) { this.statut = s; }
    public Boolean getFacturee() { return facturee; } public void setFacturee(Boolean f) { this.facturee = f; }
    public Boolean getPayee() { return payee; } public void setPayee(Boolean p) { this.payee = p; }
    public String getProjetTitre() { return projetTitre; } public void setProjetTitre(String p) { this.projetTitre = p; }
}
