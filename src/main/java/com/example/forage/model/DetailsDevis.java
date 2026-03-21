package com.example.forage.model;

public class DetailsDevis {
    private int id;
    private int idDevis;
    private String libelle;
    private double prixUnitaire;
    private double quantite;

    public DetailsDevis() {}

    public DetailsDevis(int id, int idDevis, String libelle, double prixUnitaire, double quantite) {
        this.id = id;
        this.idDevis = idDevis;
        this.libelle = libelle;
        this.prixUnitaire = prixUnitaire;
        this.quantite = quantite;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public int getIdDevis() { return idDevis; }
    public void setIdDevis(int idDevis) { this.idDevis = idDevis; }
    public String getLibelle() { return libelle; }
    public void setLibelle(String libelle) { this.libelle = libelle; }
    public double getPrixUnitaire() { return prixUnitaire; }
    public void setPrixUnitaire(double prixUnitaire) { this.prixUnitaire = prixUnitaire; }
    public double getQuantite() { return quantite; }
    public void setQuantite(double quantite) { this.quantite = quantite; }
}
