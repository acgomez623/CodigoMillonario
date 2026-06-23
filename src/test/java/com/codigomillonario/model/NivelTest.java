package com.codigomillonario.model;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Nivel — enum de dificultad")
class NivelTest {

    @Test
    @DisplayName("El enum tiene exactamente 3 valores")
    void tieneExactamenteTresValores() {
        assertEquals(3, Nivel.values().length);
    }

    @Test
    @DisplayName("Existe el nivel BASICO")
    void existeNivelBasico() {
        assertDoesNotThrow(() -> Nivel.valueOf("BASICO"));
        assertEquals(Nivel.BASICO, Nivel.valueOf("BASICO"));
    }

    @Test
    @DisplayName("Existe el nivel INTERMEDIO")
    void existeNivelIntermedio() {
        assertDoesNotThrow(() -> Nivel.valueOf("INTERMEDIO"));
        assertEquals(Nivel.INTERMEDIO, Nivel.valueOf("INTERMEDIO"));
    }

    @Test
    @DisplayName("Existe el nivel AVANZADO")
    void existeNivelAvanzado() {
        assertDoesNotThrow(() -> Nivel.valueOf("AVANZADO"));
        assertEquals(Nivel.AVANZADO, Nivel.valueOf("AVANZADO"));
    }

    @Test
    @DisplayName("El orden del enum es BASICO, INTERMEDIO, AVANZADO")
    void ordenCorrecto() {
        Nivel[] valores = Nivel.values();
        assertEquals(Nivel.BASICO,     valores[0]);
        assertEquals(Nivel.INTERMEDIO, valores[1]);
        assertEquals(Nivel.AVANZADO,   valores[2]);
    }

    @Test
    @DisplayName("Un nombre inválido lanza IllegalArgumentException")
    void nombreInvalidoLanzaExcepcion() {
        assertThrows(IllegalArgumentException.class,
                () -> Nivel.valueOf("EXPERTO"));
    }
}
