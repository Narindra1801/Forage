package com.example.forage.controller;

import com.example.forage.services.DemandeStatusService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/demande-status")
public class DemandeStatusController {
    
    private final DemandeStatusService demandeStatusService;

    public DemandeStatusController(DemandeStatusService demandeStatusService) {
        this.demandeStatusService = demandeStatusService;
    }

    @PostMapping("/{idDemande}/{idStatus}")
    public void updateStatus(@PathVariable int idDemande, @PathVariable int idStatus) {
        demandeStatusService.updateDemandeStatus(idDemande, idStatus, new java.sql.Date(System.currentTimeMillis()));
    }
}
