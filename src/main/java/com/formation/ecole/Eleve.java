package com.formation.ecole;

import java.util.ArrayList;
import java.util.List;

public class Eleve {
    private final String nom;
    private final String classe;
    private final List<Double> notes = new ArrayList<>();

    public Eleve(String nom, String classe) {
        this.nom = nom;
        this.classe = classe;
    }

    public String getNom() {
        return nom;
    }

    public String getClasse() {
        return classe;
    }

    public void ajouterNote(double note) {
        if (note < 0 || note > 20) {
            throw new IllegalArgumentException("La note doit etre comprise entre 0 et 20");
        }
        notes.add(note);
    }

    public double calculerMoyenne() {
        if (notes.isEmpty()) {
            return 0;
        }
        double somme = 0;
        for (double n : notes) {
            somme += n;
        }
        return somme / notes.size();
    }
}
