package com.example.forage.controller;

import com.example.forage.model.Demande;
import com.example.forage.services.DemandeService;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/demandes")
public class DemandeController {
    
    private final DemandeService demandeService;

    public DemandeController(DemandeService demandeService) {
        this.demandeService = demandeService;
    }

    @GetMapping
    public List<Demande> getAllDemandes() {
        return demandeService.getAllDemandes();
    }

    @PostMapping
    public void addDemande(@RequestBody Demande demande) {
        demandeService.createDemande(demande);
    }
}
