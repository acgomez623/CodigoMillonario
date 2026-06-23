package com.codigomillonario.model;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("ConfiguracionJuego — constantes del juego")
class ConfiguracionJuegoTest {

    @Test
    @DisplayName("El número de preguntas básicas debe ser 5")
    void preguntasBasicasSonCinco() {
        assertEquals(5, ConfiguracionJuego.PREGUNTAS_BASICAS);
    }

    @Test
    @DisplayName("El número de preguntas intermedias debe ser 5")
    void preguntasIntermedíasSonCinco() {
        assertEquals(5, ConfiguracionJuego.PREGUNTAS_INTERMEDIAS);
    }

    @Test
    @DisplayName("El número de preguntas avanzadas debe ser 5")
    void preguntasAvanzadasSonCinco() {
        assertEquals(5, ConfiguracionJuego.PREGUNTAS_AVANZADAS);
    }

    @Test
    @DisplayName("La suma de preguntas por nivel da 15 en total")
    void totalPreguntasEsQuince() {
        int total = ConfiguracionJuego.PREGUNTAS_BASICAS
                  + ConfiguracionJuego.PREGUNTAS_INTERMEDIAS
                  + ConfiguracionJuego.PREGUNTAS_AVANZADAS;
        assertEquals(15, total);
    }

    @Test
    @DisplayName("El tiempo por pregunta debe ser 60 segundos")
    void tiempoPorPreguntaEsSesenta() {
        assertEquals(60, ConfiguracionJuego.TIEMPO_POR_PREGUNTA);
    }

    @Test
    @DisplayName("Los saltos disponibles deben ser 3")
    void saltosDisponiblesSonTres() {
        assertEquals(3, ConfiguracionJuego.SALTOS_DISPONIBLES);
    }

    @Test
    @DisplayName("El comodín 50/50 se puede usar 1 vez")
    void comodines5050SonUno() {
        assertEquals(1, ConfiguracionJuego.COMODINES_5050);
    }

    @Test
    @DisplayName("El comodín Tutor se puede usar 1 vez")
    void comodinesTutorSonUno() {
        assertEquals(1, ConfiguracionJuego.COMODINES_TUTOR);
    }

    @Test
    @DisplayName("El primer punto seguro es la pregunta 5")
    void puntoSeguro1EsCinco() {
        assertEquals(5, ConfiguracionJuego.PUNTO_SEGURO_1);
    }

    @Test
    @DisplayName("El segundo punto seguro es la pregunta 10")
    void puntoSeguro2EsDiez() {
        assertEquals(10, ConfiguracionJuego.PUNTO_SEGURO_2);
    }

    @Test
    @DisplayName("El puntaje por acierto debe ser 100")
    void puntajePorAciertoCien() {
        assertEquals(100, ConfiguracionJuego.PUNTAJE_POR_ACIERTO);
    }
}
