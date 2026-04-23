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

    @GetMapping("/{id}")
    public Demande getDemandeById(@PathVariable int id) {
        return demandeService.getDemandeById(id);
    }

    @PostMapping
    public void addDemande(@RequestBody Demande demande) {
        demandeService.createDemande(demande);
    }

    @GetMapping("/status/{idStatus}")
    public List<Demande> getDemandesByStatus(@PathVariable int idStatus) {
        return demandeService.getDemandesByStatus(idStatus);
    }

    @GetMapping("/client/{idClient}")
    public List<Demande> getDemandesByClient(@PathVariable int idClient) {
        return demandeService.getDemandesByClient(idClient);
    }
}
