package com.example.forage.model;

public class Status {
    private int id;
    private int idDemandeStatus;
    private String libelle;

    public Status() {}

    public Status(int id, int idDemandeStatus, String libelle) {
        this.id = id;
        this.idDemandeStatus = idDemandeStatus;
        this.libelle = libelle;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public int getIdDemandeStatus() { return idDemandeStatus; }
    public void setIdDemandeStatus(int idDemandeStatus) { this.idDemandeStatus = idDemandeStatus; }
    public String getLibelle() { return libelle; }
    public void setLibelle(String libelle) { this.libelle = libelle; }
}
