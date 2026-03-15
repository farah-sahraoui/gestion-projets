package services;

import entities.Employe;
import entities.Organisme;
import entities.Projet;
import repositories.EmployeRepository;
import repositories.OrganismeRepository;
import repositories.ProjetRepository;
import dto.request.ProjetRequest;
import dto.response.ProjetResponse;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class ProjetService {

    private final ProjetRepository projetRepository;
    private final OrganismeRepository organismeRepository;
    private final EmployeRepository employeRepository;

    public ProjetService(ProjetRepository projetRepository, OrganismeRepository organismeRepository, EmployeRepository employeRepository) {
        this.projetRepository = projetRepository;
        this.organismeRepository = organismeRepository;
        this.employeRepository = employeRepository;
    }

    public List<ProjetResponse> findAll() {
        return projetRepository.findAll().stream().map(this::toResponse).collect(Collectors.toList());
    }

    public ProjetResponse findById(Long id) {
        return toResponse(projetRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Projet non trouvé : " + id)));
    }

    public ProjetResponse create(ProjetRequest req) {
        if (req.getDateFin().isBefore(req.getDateDebut()))
            throw new RuntimeException("La date de fin doit être après la date de début");
        Projet p = new Projet();
        p.setCode(req.getCode()); p.setTitre(req.getTitre());
        p.setDescription(req.getDescription());
        p.setDateDebut(req.getDateDebut()); p.setDateFin(req.getDateFin());
        p.setMontant(req.getMontant());
        Organisme org = organismeRepository.findById(req.getOrganismeId())
            .orElseThrow(() -> new RuntimeException("Organisme non trouvé : " + req.getOrganismeId()));
        p.setOrganisme(org);
        if (req.getChefProjetId() != null) {
            Employe chef = employeRepository.findById(req.getChefProjetId())
                .orElseThrow(() -> new RuntimeException("Employé non trouvé : " + req.getChefProjetId()));
            p.setChefProjet(chef);
        }
        return toResponse(projetRepository.save(p));
    }

    public ProjetResponse update(Long id, ProjetRequest req) {
        Projet p = projetRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Projet non trouvé : " + id));
        p.setTitre(req.getTitre()); p.setDescription(req.getDescription());
        p.setDateDebut(req.getDateDebut()); p.setDateFin(req.getDateFin());
        p.setMontant(req.getMontant());
        if (req.getChefProjetId() != null) {
            Employe chef = employeRepository.findById(req.getChefProjetId())
                .orElseThrow(() -> new RuntimeException("Employé non trouvé : " + req.getChefProjetId()));
            p.setChefProjet(chef);
        }
        return toResponse(projetRepository.save(p));
    }

    public void delete(Long id) {
        if (!projetRepository.existsById(id))
            throw new RuntimeException("Projet non trouvé : " + id);
        projetRepository.deleteById(id);
    }

    private ProjetResponse toResponse(Projet p) {
        ProjetResponse r = new ProjetResponse();
        r.setId(p.getId()); r.setCode(p.getCode()); r.setTitre(p.getTitre());
        r.setDescription(p.getDescription());
        r.setDateDebut(p.getDateDebut()); r.setDateFin(p.getDateFin());
        r.setMontant(p.getMontant());
        if (p.getOrganisme() != null) r.setOrganismeNom(p.getOrganisme().getNom());
        if (p.getChefProjet() != null) r.setChefProjetNom(p.getChefProjet().getNom() + " " + p.getChefProjet().getPrenom());
        return r;
    }
}
