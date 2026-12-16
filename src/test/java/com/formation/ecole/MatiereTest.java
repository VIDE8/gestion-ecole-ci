package com.formation.ecole;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MatiereTest {

    @Test
    void coefficientEstConserve() {
        Matiere maths = new Matiere("Mathematiques", 4);
        assertEquals(4, maths.getCoefficient());
    }
}
