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
    public void addDevis(@RequestBody Devis devis) {
        devisService.createDevis(devis);
    }
}
