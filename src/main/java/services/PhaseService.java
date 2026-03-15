package services;

import entities.Phase;
import entities.Projet;
import entities.StatutPhase;
import repositories.PhaseRepository;
import repositories.ProjetRepository;
import dto.request.PhaseRequest;
import dto.response.PhaseResponse;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class PhaseService {

    private final PhaseRepository phaseRepository;
    private final ProjetRepository projetRepository;

    public PhaseService(PhaseRepository phaseRepository, ProjetRepository projetRepository) {
        this.phaseRepository = phaseRepository;
        this.projetRepository = projetRepository;
    }

    public List<PhaseResponse> findByProjet(Long projetId) {
        return phaseRepository.findByProjetId(projetId).stream().map(this::toResponse).collect(Collectors.toList());
    }

    public PhaseResponse findById(Long id) {
        return toResponse(phaseRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Phase non trouvée : " + id)));
    }

    public PhaseResponse create(PhaseRequest req) {
        Projet projet = projetRepository.findById(req.getProjetId())
            .orElseThrow(() -> new RuntimeException("Projet non trouvé : " + req.getProjetId()));
        if (req.getDateDebut().isBefore(projet.getDateDebut()) || req.getDateFin().isAfter(projet.getDateFin()))
            throw new RuntimeException("Les dates de la phase doivent être dans l'intervalle du projet");
        Phase p = new Phase();
        p.setTitre(req.getTitre()); p.setDescription(req.getDescription());
        p.setDateDebut(req.getDateDebut()); p.setDateFin(req.getDateFin());
        p.setMontant(req.getMontant()); p.setProjet(projet);
        p.setStatut(StatutPhase.PLANIFIEE); p.setFacturee(false); p.setPayee(false);
        return toResponse(phaseRepository.save(p));
    }

    public PhaseResponse update(Long id, PhaseRequest req) {
        Phase p = phaseRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Phase non trouvée : " + id));
        p.setTitre(req.getTitre()); p.setDescription(req.getDescription());
        p.setDateDebut(req.getDateDebut()); p.setDateFin(req.getDateFin());
        p.setMontant(req.getMontant());
        return toResponse(phaseRepository.save(p));
    }

    public PhaseResponse changerStatut(Long id, String statut) {
        Phase p = phaseRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Phase non trouvée : " + id));
        p.setStatut(StatutPhase.valueOf(statut));
        return toResponse(phaseRepository.save(p));
    }

    public void delete(Long id) {
        if (!phaseRepository.existsById(id))
            throw new RuntimeException("Phase non trouvée : " + id);
        phaseRepository.deleteById(id);
    }

    private PhaseResponse toResponse(Phase p) {
        PhaseResponse r = new PhaseResponse();
        r.setId(p.getId()); r.setTitre(p.getTitre()); r.setDescription(p.getDescription());
        r.setDateDebut(p.getDateDebut()); r.setDateFin(p.getDateFin()); r.setMontant(p.getMontant());
        if (p.getStatut() != null) r.setStatut(p.getStatut().name());
        r.setFacturee(p.getFacturee()); r.setPayee(p.getPayee());
        if (p.getProjet() != null) r.setProjetTitre(p.getProjet().getTitre());
        return r;
    }
}
