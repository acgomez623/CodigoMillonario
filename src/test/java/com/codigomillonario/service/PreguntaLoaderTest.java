package com.codigomillonario.service;

import com.codigomillonario.model.Nivel;
import com.codigomillonario.model.Pregunta;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("PreguntaLoader — carga de preguntas desde JSON")
class PreguntaLoaderTest {

    private PreguntaLoader loader;

    @BeforeEach
    void setUp() {
        loader = new PreguntaLoader();
    }

    @Test
    @DisplayName("cargarPreguntas() no retorna null")
    void cargarPreguntasNoRetornaNull() {
        assertNotNull(loader.cargarPreguntas());
    }

    @Test
    @DisplayName("cargarPreguntas() retorna una lista no vacía")
    void cargarPreguntasRetornaListaNoVacia() {
        assertFalse(loader.cargarPreguntas().isEmpty());
    }

    @Test
    @DisplayName("El banco contiene al menos 5 preguntas de nivel BASICO")
    void bancoTieneAlMenos5PreguntasBasicas() {
        long basicas = loader.cargarPreguntas().stream()
                .filter(p -> p.getNivel() == Nivel.BASICO)
                .count();
        assertTrue(basicas >= 5,
                "Se necesitan al menos 5 preguntas BASICO para una partida, hay: " + basicas);
    }

    @Test
    @DisplayName("El banco contiene al menos 5 preguntas de nivel INTERMEDIO")
    void bancoTieneAlMenos5PreguntasIntermedias() {
        long intermedias = loader.cargarPreguntas().stream()
                .filter(p -> p.getNivel() == Nivel.INTERMEDIO)
                .count();
        assertTrue(intermedias >= 5,
                "Se necesitan al menos 5 preguntas INTERMEDIO para una partida, hay: " + intermedias);
    }

    @Test
    @DisplayName("El banco contiene al menos 5 preguntas de nivel AVANZADO")
    void bancoTieneAlMenos5PreguntasAvanzadas() {
        long avanzadas = loader.cargarPreguntas().stream()
                .filter(p -> p.getNivel() == Nivel.AVANZADO)
                .count();
        assertTrue(avanzadas >= 5,
                "Se necesitan al menos 5 preguntas AVANZADO para una partida, hay: " + avanzadas);
    }

    @Test
    @DisplayName("Todas las preguntas tienen exactamente 4 opciones de respuesta")
    void todasTienen4Opciones() {
        loader.cargarPreguntas().forEach(p ->
                assertEquals(4, p.getOpciones().size(),
                        "Pregunta " + p.getId() + " no tiene exactamente 4 opciones"));
    }

    @Test
    @DisplayName("Todas las preguntas tienen índice de respuesta correcta en rango [0, 3]")
    void todasTienenIndiceCorrectoValido() {
        loader.cargarPreguntas().forEach(p -> {
            int correcta = p.getCorrecta();
            assertTrue(correcta >= 0 && correcta <= 3,
                    "Pregunta " + p.getId() + " tiene índice de respuesta inválido: " + correcta);
        });
    }

    @Test
    @DisplayName("Todas las preguntas tienen nivel no nulo")
    void todasTienenNivelNoNulo() {
        loader.cargarPreguntas().forEach(p ->
                assertNotNull(p.getNivel(),
                        "Pregunta " + p.getId() + " tiene nivel nulo"));
    }

    @Test
    @DisplayName("Todas las preguntas tienen pista no nula ni vacía")
    void todasTienenPistaNoVacia() {
        loader.cargarPreguntas().forEach(p ->
                assertFalse(p.getPista() == null || p.getPista().isBlank(),
                        "Pregunta " + p.getId() + " no tiene pista válida para el comodín Tutor"));
    }

    @Test
    @DisplayName("Cada llamada a cargarPreguntas() retorna una lista independiente")
    void cadaLlamadaRetornaListaIndependiente() {
        List<Pregunta> primera = loader.cargarPreguntas();
        List<Pregunta> segunda = loader.cargarPreguntas();
        assertNotSame(primera, segunda,
                "cargarPreguntas() debe retornar instancias de lista distintas");
    }
}
