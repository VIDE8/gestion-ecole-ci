package com.formation.ecole;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

class EcoleTest {

    @Test
    void moyenneEstCorrecte() {
        Eleve eleve = new Eleve("Kofi", "6eme");
        eleve.ajouterNote(10);
        eleve.ajouterNote(14);
        assertEquals(12.0, eleve.calculerMoyenne(), 0.001);
    }

    @Test
    void inscriptionAugmenteLEffectif() {
        Ecole ecole = new Ecole();
        ecole.inscrire(new Eleve("Ama", "5eme"));
        ecole.inscrire(new Eleve("Yao", "6eme"));
        assertEquals(2, ecole.effectif());
        assertEquals(1, ecole.elevesDeClasse("6eme").size());
    }

    @Test
    void noteInvalideEstRefusee() {
        Eleve eleve = new Eleve("Kofi", "6eme");
        assertThrows(IllegalArgumentException.class, () -> eleve.ajouterNote(25));
    }
}
