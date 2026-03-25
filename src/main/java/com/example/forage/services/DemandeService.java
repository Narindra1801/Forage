package com.example.forage.services;

import com.example.forage.model.Demande;
import com.example.forage.repository.DemandeRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class DemandeService {
    
    private final DemandeRepository demandeRepository;

    public DemandeService(DemandeRepository demandeRepository) {
        this.demandeRepository = demandeRepository;
    }

    public List<Demande> getAllDemandes() {
        return demandeRepository.findAll();
    }

    public void createDemande(Demande demande) {
        demandeRepository.save(demande);
    }
    // public void delete(Long id){
    //     demandeRepository.deleteByid(id);
    // }
}
