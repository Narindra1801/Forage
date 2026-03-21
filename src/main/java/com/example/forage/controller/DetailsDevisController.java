package com.example.forage.controller;

import com.example.forage.model.DetailsDevis;
import com.example.forage.services.DetailsDevisService;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/details-devis")
public class DetailsDevisController {
    
    private final DetailsDevisService detailsDevisService;

    public DetailsDevisController(DetailsDevisService detailsDevisService) {
        this.detailsDevisService = detailsDevisService;
    }

    @GetMapping("/{idDevis}")
    public List<DetailsDevis> getDetailsByDevis(@PathVariable int idDevis) {
        return detailsDevisService.getDetailsByDevis(idDevis);
    }

    @PostMapping
    public void addDetailsDevis(@RequestBody DetailsDevis detail) {
        detailsDevisService.createDetailsDevis(detail);
    }
}
