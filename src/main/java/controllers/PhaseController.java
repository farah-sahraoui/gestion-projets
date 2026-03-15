package controllers;

import dto.request.PhaseRequest;
import dto.response.PhaseResponse;
import services.PhaseService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/phases")
@CrossOrigin(origins = "*")
public class PhaseController {

    private final PhaseService phaseService;

    public PhaseController(PhaseService phaseService) {
        this.phaseService = phaseService;
    }

    @GetMapping("/projet/{projetId}")
    public ResponseEntity<List<PhaseResponse>> getByProjet(@PathVariable Long projetId) {
        return ResponseEntity.ok(phaseService.findByProjet(projetId));
    }

    @GetMapping("/{id}")
    public ResponseEntity<PhaseResponse> getById(@PathVariable Long id) {
        return ResponseEntity.ok(phaseService.findById(id));
    }

    @PostMapping
    public ResponseEntity<PhaseResponse> create(@Valid @RequestBody PhaseRequest req) {
        return ResponseEntity.status(HttpStatus.CREATED).body(phaseService.create(req));
    }

    @PutMapping("/{id}")
    public ResponseEntity<PhaseResponse> update(@PathVariable Long id, @Valid @RequestBody PhaseRequest req) {
        return ResponseEntity.ok(phaseService.update(id, req));
    }

    @PatchMapping("/{id}/statut")
    public ResponseEntity<PhaseResponse> changerStatut(@PathVariable Long id, @RequestParam String statut) {
        return ResponseEntity.ok(phaseService.changerStatut(id, statut));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        phaseService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
