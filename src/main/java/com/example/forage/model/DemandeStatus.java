package com.example.forage.model;

import java.time.LocalDateTime;

public class DemandeStatus {
    private int id;
    private int idDemande;
    private int idStatus;
    private LocalDateTime daty;
    private String observation;
    private String clientName;
    private String district;
    private String lieu;

    public DemandeStatus() {}

    public DemandeStatus(int id, int idDemande, int idStatus, LocalDateTime daty, String observation) {
        this.id = id;
        this.idDemande = idDemande;
        this.idStatus = idStatus;
        this.daty = daty;
        this.observation = observation;
    }

    public DemandeStatus(int id, int idDemande, int idStatus, LocalDateTime daty, String observation, String clientName, String district, String lieu) {
        this.id = id;
        this.idDemande = idDemande;
        this.idStatus = idStatus;
        this.daty = daty;
        this.observation = observation;
        this.clientName = clientName;
        this.district = district;
        this.lieu = lieu;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public int getIdDemande() { return idDemande; }
    public void setIdDemande(int idDemande) { this.idDemande = idDemande; }
    public int getIdStatus() { return idStatus; }
    public void setIdStatus(int idStatus) { this.idStatus = idStatus; }
    public LocalDateTime getDaty() { return daty; }
    public void setDaty(LocalDateTime daty) { this.daty = daty; }
    public String getObservation() { return observation; }
    public void setObservation(String observation) { this.observation = observation; }
    public String getClientName() { return clientName; }
    public void setClientName(String clientName) { this.clientName = clientName; }
    public String getDistrict() { return district; }
    public void setDistrict(String district) { this.district = district; }
    public String getLieu() { return lieu; }
    public void setLieu(String lieu) { this.lieu = lieu; }
}
