package com.formation.ecole;

import java.util.ArrayList;
import java.util.List;

public class Ecole {
    private final List<Eleve> eleves = new ArrayList<>();

    public void inscrire(Eleve eleve) {
        eleves.add(eleve);
    }

    public int effectif() {
        return eleves.size();
    }

    public List<Eleve> elevesDeClasse(String classe) {
        List<Eleve> resultat = new ArrayList<>();
        for (Eleve e : eleves) {
            if (e.getClasse().equals(classe)) {
                resultat.add(e);
            }
        }
        return resultat;
    }
}
