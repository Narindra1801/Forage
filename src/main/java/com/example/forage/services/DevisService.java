package com.example.forage.services;

import com.example.forage.model.Devis;
import com.example.forage.repository.DevisRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class DevisService {
    
    private final DevisRepository devisRepository;

    public DevisService(DevisRepository devisRepository) {
        this.devisRepository = devisRepository;
    }

    public List<Devis> getAllDevis() {
        return devisRepository.findAll();
    }

    public void createDevis(Devis devis) {
        devisRepository.save(devis);
    }
}
