package com.example.forage.model;

public class DetailsDevis {
    private int id;
    private int idDevis;
    private String libelle;
    private double pu;
    private int quantite;

    public DetailsDevis() {}

    public DetailsDevis(int id, int idDevis, String libelle, double pu, int quantite) {
        this.id = id;
        this.idDevis = idDevis;
        this.libelle = libelle;
        this.pu = pu;
        this.quantite = quantite;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public int getIdDevis() { return idDevis; }
    public void setIdDevis(int idDevis) { this.idDevis = idDevis; }
    public String getLibelle() { return libelle; }
    public void setLibelle(String libelle) { this.libelle = libelle; }
    public double getPu() { return pu; }
    public void setPu(double pu) { this.pu = pu; }
    public int getQuantite() { return quantite; }
    public void setQuantite(int quantite) { this.quantite = quantite; }
}
