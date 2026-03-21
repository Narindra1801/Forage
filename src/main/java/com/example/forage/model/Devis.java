package com.example.forage.model;

import java.sql.Timestamp;

public class Devis {
    private int id;
    private int idClient;
    private int idTypeDevis;
    private Timestamp dateCreation;
    private double montantTotal;

    public Devis() {}

    public Devis(int id, int idClient, int idTypeDevis, Timestamp dateCreation, double montantTotal) {
        this.id = id;
        this.idClient = idClient;
        this.idTypeDevis = idTypeDevis;
        this.dateCreation = dateCreation;
        this.montantTotal = montantTotal;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public int getIdClient() { return idClient; }
    public void setIdClient(int idClient) { this.idClient = idClient; }
    public int getIdTypeDevis() { return idTypeDevis; }
    public void setIdTypeDevis(int idTypeDevis) { this.idTypeDevis = idTypeDevis; }
    public Timestamp getDateCreation() { return dateCreation; }
    public void setDateCreation(Timestamp dateCreation) { this.dateCreation = dateCreation; }
    public double getMontantTotal() { return montantTotal; }
    public void setMontantTotal(double montantTotal) { this.montantTotal = montantTotal; }
}
