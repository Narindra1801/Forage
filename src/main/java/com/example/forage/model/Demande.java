package com.example.forage.model;

import java.sql.Date;

public class Demande {
    private int id;
    private int idClient;
    private String district;
    private String lieu;
    private Date daty;

    public Demande() {}

    public Demande(int id, int idClient, String district, String lieu, Date daty) {
        this.id = id;
        this.idClient = idClient;
        this.district = district;
        this.lieu = lieu;
        this.daty = daty;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public int getIdClient() { return idClient; }
    public void setIdClient(int idClient) { this.idClient = idClient; }
    public String getDistrict() { return district; }
    public void setDistrict(String district) { this.district = district; }
    public String getLieu() { return lieu; }
    public void setLieu(String lieu) { this.lieu = lieu; }
    public Date getDaty() { return daty; }
    public void setDaty(Date daty) { this.daty = daty; }
}
