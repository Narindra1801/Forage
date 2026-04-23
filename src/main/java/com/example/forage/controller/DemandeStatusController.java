package com.example.forage.controller;

import com.example.forage.model.DemandeStatus;
import com.example.forage.services.DemandeStatusService;
import com.example.forage.repository.DemandeStatusRepository;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/demande-status")
public class DemandeStatusController {
    
    private final DemandeStatusService demandeStatusService;

    public DemandeStatusController(DemandeStatusService demandeStatusService) {
        this.demandeStatusService = demandeStatusService;
    }

    @GetMapping
    public List<DemandeStatus> getHistory(@RequestParam(required = false) Integer idDemande) {
        if (idDemande != null) {
            return demandeStatusService.findByDemande(idDemande);
        }
        return demandeStatusService.findAll();
    }

    @PostMapping
    public void addStatus(@RequestBody DemandeStatus status) {
        if (status.getDaty() == null) {
            status.setDaty(LocalDateTime.now());
        }
        demandeStatusService.updateDemandeStatus(
            status.getIdDemande(), 
            status.getIdStatus(), 
            status.getDaty(), 
            status.getObservation()
        );
    }

    @PutMapping("/{id}/observation")
    public void updateObservation(@PathVariable int id, @RequestBody String observation) {
        // Enlever les guillemets si envoyés par JSON string direct
        if (observation.startsWith("\"") && observation.endsWith("\"")) {
            observation = observation.substring(1, observation.length() - 1);
        }
        demandeStatusService.updateObservation(id, observation);
    }

    @DeleteMapping("/{id}")
    public void deleteStatus(@PathVariable int id) {
        demandeStatusService.deleteById(id);
    }
}
