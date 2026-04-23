package com.example.forage.model;

import java.util.List;

public class DevisRequestDTO {
    private int idDemande;
    private int idTypeDevis;
    private List<DetailsDevis> prestations;

    public DevisRequestDTO() {}

    public DevisRequestDTO(int idDemande, int idTypeDevis, List<DetailsDevis> prestations) {
        this.idDemande = idDemande;
        this.idTypeDevis = idTypeDevis;
        this.prestations = prestations;
    }

    public int getIdDemande() {
        return idDemande;
    }

    public void setIdDemande(int idDemande) {
        this.idDemande = idDemande;
    }

    public int getIdTypeDevis() {
        return idTypeDevis;
    }

    public void setIdTypeDevis(int idTypeDevis) {
        this.idTypeDevis = idTypeDevis;
    }

    public List<DetailsDevis> getPrestations() {
        return prestations;
    }

    public void setPrestations(List<DetailsDevis> prestations) {
        this.prestations = prestations;
    }
}
