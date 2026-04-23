package com.example.forage.services;

import com.example.forage.model.DemandeStatus;
import com.example.forage.repository.DemandeStatusRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class DemandeStatusService {

    private final DemandeStatusRepository demandeStatusRepository;

    public DemandeStatusService(DemandeStatusRepository demandeStatusRepository) {
        this.demandeStatusRepository = demandeStatusRepository;
    }

    public List<DemandeStatus> findAll() {
        return demandeStatusRepository.findAll();
    }

    public List<DemandeStatus> findByDemande(int idDemande) {
        return demandeStatusRepository.findByDemande(idDemande);
    }

    public void updateDemandeStatus(int idDemande, int idStatus, java.time.LocalDateTime daty, String observation) {
        demandeStatusRepository.updateStatus(idDemande, idStatus, daty, observation);
    }

    public void updateObservation(int id, String observation) {
        demandeStatusRepository.updateObservation(id, observation);
    }

    public void deleteById(int id) {
        demandeStatusRepository.deleteById(id);
    }
}
