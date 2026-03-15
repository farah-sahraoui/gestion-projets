package dto.response;

public class OrganismeResponse {
    private Long id;
    private String code;
    private String nom;
    private String adresse;
    private String telephone;
    private String email;
    private String contactPrincipal;

    public OrganismeResponse() {}
    public OrganismeResponse(Long id, String code, String nom, String adresse, String telephone, String email, String contactPrincipal) {
        this.id = id; this.code = code; this.nom = nom; this.adresse = adresse;
        this.telephone = telephone; this.email = email; this.contactPrincipal = contactPrincipal;
    }
    public Long getId() { return id; } public void setId(Long id) { this.id = id; }
    public String getCode() { return code; } public void setCode(String code) { this.code = code; }
    public String getNom() { return nom; } public void setNom(String nom) { this.nom = nom; }
    public String getAdresse() { return adresse; } public void setAdresse(String adresse) { this.adresse = adresse; }
    public String getTelephone() { return telephone; } public void setTelephone(String telephone) { this.telephone = telephone; }
    public String getEmail() { return email; } public void setEmail(String email) { this.email = email; }
    public String getContactPrincipal() { return contactPrincipal; } public void setContactPrincipal(String c) { this.contactPrincipal = c; }
}
