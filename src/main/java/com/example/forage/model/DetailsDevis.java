package com.example.forage.model;

public class DetailsDevis {
    private int id;
    private int idDevis;
    private String libelle;
    private double montant;

    public DetailsDevis() {}

    public DetailsDevis(int id, int idDevis, String libelle, double montant) {
        this.id = id;
        this.idDevis = idDevis;
        this.libelle = libelle;
        this.montant = montant;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public int getIdDevis() { return idDevis; }
    public void setIdDevis(int idDevis) { this.idDevis = idDevis; }
    public String getLibelle() { return libelle; }
    public void setLibelle(String libelle) { this.libelle = libelle; }
    public double getMontant() { return montant; }
    public void setMontant(double montant) { this.montant = montant; }
}
