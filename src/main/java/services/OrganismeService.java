package services;

import entities.Organisme;
import repositories.OrganismeRepository;
import dto.request.OrganismeRequest;
import dto.response.OrganismeResponse;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class OrganismeService {

    private final OrganismeRepository organismeRepository;

    public OrganismeService(OrganismeRepository organismeRepository) {
        this.organismeRepository = organismeRepository;
    }

    public List<OrganismeResponse> findAll() {
        return organismeRepository.findAll().stream().map(this::toResponse).collect(Collectors.toList());
    }

    public OrganismeResponse findById(Long id) {
        Organisme o = organismeRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Organisme non trouvé : " + id));
        return toResponse(o);
    }

    public OrganismeResponse create(OrganismeRequest req) {
        if (organismeRepository.existsByCode(req.getCode()))
            throw new RuntimeException("Code déjà utilisé : " + req.getCode());
        Organisme o = new Organisme();
        o.setCode(req.getCode()); o.setNom(req.getNom());
        o.setAdresse(req.getAdresse()); o.setTelephone(req.getTelephone());
        o.setEmail(req.getEmail()); o.setContactPrincipal(req.getContactPrincipal());
        return toResponse(organismeRepository.save(o));
    }

    public OrganismeResponse update(Long id, OrganismeRequest req) {
        Organisme o = organismeRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Organisme non trouvé : " + id));
        o.setNom(req.getNom()); o.setAdresse(req.getAdresse());
        o.setTelephone(req.getTelephone()); o.setEmail(req.getEmail());
        o.setContactPrincipal(req.getContactPrincipal());
        return toResponse(organismeRepository.save(o));
    }

    public void delete(Long id) {
        if (!organismeRepository.existsById(id))
            throw new RuntimeException("Organisme non trouvé : " + id);
        organismeRepository.deleteById(id);
    }

    private OrganismeResponse toResponse(Organisme o) {
        return new OrganismeResponse(o.getId(), o.getCode(), o.getNom(),
            o.getAdresse(), o.getTelephone(), o.getEmail(), o.getContactPrincipal());
    }
}
