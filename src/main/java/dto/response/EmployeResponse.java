package dto.response;

import java.time.LocalDate;

public class EmployeResponse {
    private Long id;
    private String matricule;
    private String nom;
    private String prenom;
    private String login;
    private String email;
    private LocalDate dateEmbauche;
    private Boolean actif;
    private String profilCode;

    public EmployeResponse() {}
    public Long getId() { return id; } public void setId(Long id) { this.id = id; }
    public String getMatricule() { return matricule; } public void setMatricule(String m) { this.matricule = m; }
    public String getNom() { return nom; } public void setNom(String n) { this.nom = n; }
    public String getPrenom() { return prenom; } public void setPrenom(String p) { this.prenom = p; }
    public String getLogin() { return login; } public void setLogin(String l) { this.login = l; }
    public String getEmail() { return email; } public void setEmail(String e) { this.email = e; }
    public LocalDate getDateEmbauche() { return dateEmbauche; } public void setDateEmbauche(LocalDate d) { this.dateEmbauche = d; }
    public Boolean getActif() { return actif; } public void setActif(Boolean a) { this.actif = a; }
    public String getProfilCode() { return profilCode; } public void setProfilCode(String p) { this.profilCode = p; }
}
