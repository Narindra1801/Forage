package com.example.forage.model;

import java.sql.Date;

public class DemandeStatus {
    private int id;
    private int idDemande;
    private int idStatus;
    private Date daty;

    public DemandeStatus() {}

    public DemandeStatus(int id, int idDemande, int idStatus, Date daty) {
        this.id = id;
        this.idDemande = idDemande;
        this.idStatus = idStatus;
        this.daty = daty;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public int getIdDemande() { return idDemande; }
    public void setIdDemande(int idDemande) { this.idDemande = idDemande; }
    public int getIdStatus() { return idStatus; }
    public void setIdStatus(int idStatus) { this.idStatus = idStatus; }
    public Date getDaty() { return daty; }
    public void setDaty(Date daty) { this.daty = daty; }
}
