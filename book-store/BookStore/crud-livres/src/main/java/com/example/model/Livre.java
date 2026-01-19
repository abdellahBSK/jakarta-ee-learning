package com.example.model;

import java.io.Serializable;

public class Livre implements Serializable {
    private int id;
    private String titre;
    private String auteur;
    private static final long serialVersionUID = 1L;


    public Livre() {}

    public Livre(int id, String titre, String auteur) {
        this.id = id;
        this.titre = titre;
        this.auteur = auteur;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getTitre() { return titre; }
    public void setTitre(String titre) { this.titre = titre; }

    public String getAuteur() { return auteur; }
    public void setAuteur(String auteur) { this.auteur = auteur; }
}
