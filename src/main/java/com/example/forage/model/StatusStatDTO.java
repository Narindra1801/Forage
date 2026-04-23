package com.example.forage.model;

public class StatusStatDTO {
    private int id;
    private String libelle;
    private int count;

    public StatusStatDTO() {}

    public StatusStatDTO(int id, String libelle, int count) {
        this.id = id;
        this.libelle = libelle;
        this.count = count;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getLibelle() {
        return libelle;
    }

    public void setLibelle(String libelle) {
        this.libelle = libelle;
    }

    public int getCount() {
        return count;
    }

    public void setCount(int count) {
        this.count = count;
    }
}
