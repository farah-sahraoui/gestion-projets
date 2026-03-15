package dto.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import java.time.LocalDate;

public class EmployeRequest {
    @NotBlank private String matricule;
    @NotBlank private String nom;
    @NotBlank private String prenom;
    @NotBlank private String login;
    @Email @NotBlank private String email;
    private LocalDate dateEmbauche;
    private Long profilId;

    public String getMatricule() { return matricule; } public void setMatricule(String m) { this.matricule = m; }
    public String getNom() { return nom; } public void setNom(String n) { this.nom = n; }
    public String getPrenom() { return prenom; } public void setPrenom(String p) { this.prenom = p; }
    public String getLogin() { return login; } public void setLogin(String l) { this.login = l; }
    public String getEmail() { return email; } public void setEmail(String e) { this.email = e; }
    public LocalDate getDateEmbauche() { return dateEmbauche; } public void setDateEmbauche(LocalDate d) { this.dateEmbauche = d; }
    public Long getProfilId() { return profilId; } public void setProfilId(Long p) { this.profilId = p; }
}
