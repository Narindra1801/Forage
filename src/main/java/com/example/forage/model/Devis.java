package com.example.forage.model;

import java.time.LocalDateTime;

public class Devis {
    private int id;
    private int idTypeDevis;
    private int idDemande;
    private double montantTotal;
    private LocalDateTime daty;

    public Devis() {}

    public Devis(int id, int idTypeDevis, int idDemande, double montantTotal, LocalDateTime daty) {
        this.id = id;
        this.idTypeDevis = idTypeDevis;
        this.idDemande = idDemande;
        this.montantTotal = montantTotal;
        this.daty = daty;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public int getIdTypeDevis() { return idTypeDevis; }
    public void setIdTypeDevis(int idTypeDevis) { this.idTypeDevis = idTypeDevis; }
    public int getIdDemande() { return idDemande; }
    public void setIdDemande(int idDemande) { this.idDemande = idDemande; }
    public double getMontantTotal() { return montantTotal; }
    public void setMontantTotal(double montantTotal) { this.montantTotal = montantTotal; }
    public LocalDateTime getDaty() { return daty; }
    public void setDaty(LocalDateTime daty) { this.daty = daty; }
}
