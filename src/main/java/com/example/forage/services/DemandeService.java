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

    public Demande getDemandeById(int id) {
        return demandeRepository.findById(id);
    }

    public void createDemande(Demande demande) {
        // Eviter NullPointerException si le frontend n'envoie pas de date
        if (demande.getDaty() == null) {
            demande.setDaty(java.time.LocalDateTime.now());
        }
        int idDemande = demandeRepository.save(demande);
        if (idDemande != -1) {
            // Statut initial par défaut : 1 (En attente)
            demandeStatusRepository.updateStatus(idDemande, 1, java.time.LocalDateTime.now(), "Status initial");
        }
    }
    // public void delete(Long id){
    //     demandeRepository.deleteByid(id);
    public List<Demande> getDemandesByStatus(int idStatus) {
        return demandeRepository.findByStatus(idStatus);
    }

    public List<Demande> getDemandesByClient(int idClient) {
        return demandeRepository.findByClient(idClient);
    }
}
