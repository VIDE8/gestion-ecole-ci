package com.formation.ecole;

public class Matiere {
    private final String nom;
    private final int coefficient;

    public Matiere(String nom, int coefficient) {
        this.nom = nom;
        this.coefficient = coefficient;
    }

    public String getNom() {
        return nom;
    }

    public int getCoefficient() {
        return coefficient;
    }
}
