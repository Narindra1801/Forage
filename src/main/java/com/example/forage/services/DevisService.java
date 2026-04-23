package com.example.forage.services;

import com.example.forage.model.Devis;
import com.example.forage.model.DetailsDevis;
import com.example.forage.model.DevisRequestDTO;
import com.example.forage.repository.DevisRepository;
import com.example.forage.repository.DetailsDevisRepository;
import com.example.forage.repository.DemandeStatusRepository;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class DevisService {
    
    private final DevisRepository devisRepository;
    private final DetailsDevisRepository detailsDevisRepository;
    private final DemandeStatusRepository demandeStatusRepository;

    public DevisService(DevisRepository devisRepository, DetailsDevisRepository detailsDevisRepository, DemandeStatusRepository demandeStatusRepository) {
        this.devisRepository = devisRepository;
        this.detailsDevisRepository = detailsDevisRepository;
        this.demandeStatusRepository = demandeStatusRepository;
    }

    public List<Devis> getAllDevis() {
        return devisRepository.findAll();
    }

    public void createDevis(Devis devis) {
        devisRepository.save(devis);
    }
    
    public void createDevisComplet(DevisRequestDTO dto) {
        if (dto.getPrestations() == null || dto.getPrestations().isEmpty()) {
            throw new IllegalArgumentException("Le devis doit contenir au moins une prestation");
        }
        
        double montantTotal = 0;
        for (DetailsDevis detail : dto.getPrestations()) {
    
        if (detail.getPu() >= 1000000) {
            System.out.println("Remise de 10% appliquée sur un Prix Unitaire !");
            double nouveauPu = detail.getPu() * 0.90;
            detail.setPu(nouveauPu);
        }

        montantTotal += (detail.getPu() * detail.getQuantite());
    }
        
        Devis devis = new Devis();
        devis.setIdDemande(dto.getIdDemande());
        devis.setIdTypeDevis(dto.getIdTypeDevis());
        devis.setMontantTotal(montantTotal);
        devis.setDaty(LocalDateTime.now());
        
        int idDevisCree = devisRepository.save(devis);
        
        if (idDevisCree == -1) {
             throw new RuntimeException("Erreur lors de la création du devis");
        }
        
        for (DetailsDevis detail : dto.getPrestations()) {
            detail.setIdDevis(idDevisCree);
            detailsDevisRepository.save(detail);
        }
        
        int idStatus = (dto.getIdTypeDevis() == 1) ? 2 : 3;
        demandeStatusRepository.updateStatus(dto.getIdDemande(), idStatus, LocalDateTime.now(), "Automatique: Création de devis");
    }

    public double getChiffreAffaire() {
        return devisRepository.getChiffreAffaireGlobal();
    }

    public List<Devis> getDevisByDemande(int idDemande) {
        return devisRepository.findByDemande(idDemande);
    }

    public List<Devis> getDevisByType(int idType) {
        return devisRepository.findByTypeDevis(idType);
    }
}
