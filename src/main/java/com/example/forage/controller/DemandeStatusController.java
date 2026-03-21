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

    @PostMapping("/{idStatus}")
    public void updateStatus(@PathVariable int idStatus) {
        demandeStatusService.updateDemandeStatus(idStatus, new java.sql.Date(System.currentTimeMillis()));
    }
}
