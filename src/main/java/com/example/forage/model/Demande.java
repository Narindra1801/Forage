package com.example.forage.model;

import java.time.LocalDateTime;

public class Demande {
    private int id;
    private int idClient;
    private String district;
    private String lieu;
    private LocalDateTime daty;
    private String status;
    private String clientName;

    public Demande() {}

    public Demande(int id, int idClient, String district, String lieu, LocalDateTime daty, String status, String clientName) {
        this.id = id;
        this.idClient = idClient;
        this.district = district;
        this.lieu = lieu;
        this.daty = daty;
        this.status = status;
        this.clientName = clientName;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public int getIdClient() { return idClient; }
    public void setIdClient(int idClient) { this.idClient = idClient; }
    public String getDistrict() { return district; }
    public void setDistrict(String district) { this.district = district; }
    public String getLieu() { return lieu; }
    public void setLieu(String lieu) { this.lieu = lieu; }
    public LocalDateTime getDaty() { return daty; }
    public void setDaty(LocalDateTime daty) { this.daty = daty; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public String getClientName() { return clientName; }
    public void setClientName(String clientName) { this.clientName = clientName; }
}
