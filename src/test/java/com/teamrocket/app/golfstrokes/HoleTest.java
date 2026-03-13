package com.teamrocket.app.golfstrokes;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class HoleTest {

    private Hole hole;

    @BeforeEach
    void setUp() {
        // Configurar un objeto Hole con número 1 y par 4
        hole = new Hole((byte) 1, (byte) 4);
    }

    @Test
    void testConstructor() {
        // Verificar que el constructor asigna correctamente los valores
        assertEquals((byte) 1, hole.getNumber());
        assertEquals((byte) 4, hole.getPar());
    }

    @Test
    void testGetNumber() {
        // Verificar que getNumber devuelve el valor correcto
        assertEquals((byte) 1, hole.getNumber());
    }

    @Test
    void testGetPar() {
        // Verificar que getPar devuelve el valor correcto
        assertEquals((byte) 4, hole.getPar());
    }
}