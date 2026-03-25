package com.example.forage.services;

import com.example.forage.repository.DemandeStatusRepository;
import org.springframework.stereotype.Service;

@Service
public class DemandeStatusService {
    
    private final DemandeStatusRepository demandeStatusRepository;

    public DemandeStatusService(DemandeStatusRepository demandeStatusRepository) {
        this.demandeStatusRepository = demandeStatusRepository;
    }

    public void updateDemandeStatus(int idDemande, int idStatus, java.sql.Date daty) {
        demandeStatusRepository.updateStatus(idDemande, idStatus, daty);
    }
}
