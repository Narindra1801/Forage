package com.example.forage.services;

import com.example.forage.model.Demande;
import com.example.forage.repository.DemandeRepository;
import com.example.forage.repository.DemandeStatusRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class DemandeService {
    
    private final DemandeRepository demandeRepository;
    private final DemandeStatusRepository demandeStatusRepository;

    public DemandeService(DemandeRepository demandeRepository, DemandeStatusRepository demandeStatusRepository) {
        this.demandeRepository = demandeRepository;
        this.demandeStatusRepository = demandeStatusRepository;
    }

    public List<Demande> getAllDemandes() {
        return demandeRepository.findAll();
    }

    public void createDemande(Demande demande) {
        int idDemande = demandeRepository.save(demande);
        if (idDemande != -1) {
            // Statut initial par défaut : 1 (En attente)
            demandeStatusRepository.updateStatus(idDemande, 1, new java.sql.Date(System.currentTimeMillis()));
        }
    }
    // public void delete(Long id){
    //     demandeRepository.deleteByid(id);
    // }
}
