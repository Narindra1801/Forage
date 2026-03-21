package com.example.forage.controller;

import com.example.forage.model.TypeDevis;
import com.example.forage.services.TypeDevisService;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/type-devis")
public class TypeDevisController {
    
    private final TypeDevisService typeDevisService;

    public TypeDevisController(TypeDevisService typeDevisService) {
        this.typeDevisService = typeDevisService;
    }

    @GetMapping
    public List<TypeDevis> getAllTypeDevis() {
        return typeDevisService.getAllTypeDevis();
    }

    @PostMapping
    public void addTypeDevis(@RequestBody TypeDevis typeDevis) {
        typeDevisService.createTypeDevis(typeDevis);
    }
}
