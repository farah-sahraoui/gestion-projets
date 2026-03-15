package controllers;

import dto.request.OrganismeRequest;
import dto.response.OrganismeResponse;
import services.OrganismeService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/organismes")
@CrossOrigin(origins = "*")
public class OrganismeController {

    private final OrganismeService organismeService;

    public OrganismeController(OrganismeService organismeService) {
        this.organismeService = organismeService;
    }

    @GetMapping
    public ResponseEntity<List<OrganismeResponse>> getAll() {
        return ResponseEntity.ok(organismeService.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<OrganismeResponse> getById(@PathVariable Long id) {
        return ResponseEntity.ok(organismeService.findById(id));
    }

    @PostMapping
    public ResponseEntity<OrganismeResponse> create(@Valid @RequestBody OrganismeRequest req) {
        return ResponseEntity.status(HttpStatus.CREATED).body(organismeService.create(req));
    }

    @PutMapping("/{id}")
    public ResponseEntity<OrganismeResponse> update(@PathVariable Long id, @Valid @RequestBody OrganismeRequest req) {
        return ResponseEntity.ok(organismeService.update(id, req));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        organismeService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
