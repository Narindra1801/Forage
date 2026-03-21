package com.example.forage.services;

import com.example.forage.model.DetailsDevis;
import com.example.forage.repository.DetailsDevisRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class DetailsDevisService {
    
    private final DetailsDevisRepository detailsDevisRepository;

    public DetailsDevisService(DetailsDevisRepository detailsDevisRepository) {
        this.detailsDevisRepository = detailsDevisRepository;
    }

    public List<DetailsDevis> getDetailsByDevis(int idDevis) {
        return detailsDevisRepository.findByDevisId(idDevis);
    }

    public void createDetailsDevis(DetailsDevis detail) {
        detailsDevisRepository.save(detail);
    }
}
