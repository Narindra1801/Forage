package com.example.forage.controller;

import com.example.forage.model.Devis;
import com.example.forage.services.DevisService;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/devis")
public class DevisController {
    
    private final DevisService devisService;

    public DevisController(DevisService devisService) {
        this.devisService = devisService;
    }

    @GetMapping
    public List<Devis> getAllDevis() {
        return devisService.getAllDevis();
    }

    @PostMapping
    public void addDevis(@RequestBody com.example.forage.model.DevisRequestDTO dto) {
        devisService.createDevisComplet(dto);
    }

    @GetMapping("/chiffre-affaire")
    public double checkChiffreAffaire() {
        return devisService.getChiffreAffaire();
    }

    @GetMapping("/demande/{idDemande}")
    public List<Devis> getDevisByDemande(@PathVariable int idDemande) {
        return devisService.getDevisByDemande(idDemande);
    }

    @GetMapping("/type/{idType}")
    public List<Devis> getDevisByType(@PathVariable int idType) {
        return devisService.getDevisByType(idType);
    }
}
