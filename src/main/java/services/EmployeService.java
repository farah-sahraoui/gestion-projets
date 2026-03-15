package services;

import entities.Employe;
import entities.Profil;
import repositories.EmployeRepository;
import repositories.ProfilRepository;
import dto.request.EmployeRequest;
import dto.response.EmployeResponse;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class EmployeService {

    private final EmployeRepository employeRepository;
    private final ProfilRepository profilRepository;

    public EmployeService(EmployeRepository employeRepository, ProfilRepository profilRepository) {
        this.employeRepository = employeRepository;
        this.profilRepository = profilRepository;
    }

    public List<EmployeResponse> findAll() {
        return employeRepository.findAll().stream().map(this::toResponse).collect(Collectors.toList());
    }

    public EmployeResponse findById(Long id) {
        return toResponse(employeRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Employé non trouvé : " + id)));
    }

    public EmployeResponse create(EmployeRequest req) {
        Employe e = new Employe();
        e.setMatricule(req.getMatricule());
        e.setNom(req.getNom()); e.setPrenom(req.getPrenom());
        e.setLogin(req.getLogin()); e.setEmail(req.getEmail());
        e.setDateEmbauche(req.getDateEmbauche()); e.setActif(true);
        if (req.getProfilId() != null) {
            Profil p = profilRepository.findById(req.getProfilId())
                .orElseThrow(() -> new RuntimeException("Profil non trouvé : " + req.getProfilId()));
            e.setProfil(p);
        }
        return toResponse(employeRepository.save(e));
    }

    public EmployeResponse update(Long id, EmployeRequest req) {
        Employe e = employeRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Employé non trouvé : " + id));
        e.setNom(req.getNom()); e.setPrenom(req.getPrenom());
        e.setEmail(req.getEmail()); e.setDateEmbauche(req.getDateEmbauche());
        if (req.getProfilId() != null) {
            Profil p = profilRepository.findById(req.getProfilId())
                .orElseThrow(() -> new RuntimeException("Profil non trouvé : " + req.getProfilId()));
            e.setProfil(p);
        }
        return toResponse(employeRepository.save(e));
    }

    public void delete(Long id) {
        Employe e = employeRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Employé non trouvé : " + id));
        e.setActif(false);
        employeRepository.save(e);
    }

    private EmployeResponse toResponse(Employe e) {
        EmployeResponse r = new EmployeResponse();
        r.setId(e.getId()); r.setMatricule(e.getMatricule());
        r.setNom(e.getNom()); r.setPrenom(e.getPrenom());
        r.setLogin(e.getLogin()); r.setEmail(e.getEmail());
        r.setDateEmbauche(e.getDateEmbauche()); r.setActif(e.getActif());
        if (e.getProfil() != null) r.setProfilCode(e.getProfil().getCode());
        return r;
    }
}
