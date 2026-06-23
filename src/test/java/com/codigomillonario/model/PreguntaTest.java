package com.codigomillonario.model;

import com.codigomillonario.service.PreguntaLoader;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Pregunta — modelo de datos")
class PreguntaTest {

    // Usamos la primera pregunta del JSON (id=1001) como caso de prueba conocido
    private static Pregunta preguntaConocida;
    private static List<Pregunta> todasLasPreguntas;

    @BeforeAll
    static void cargarPreguntas() {
        todasLasPreguntas = new PreguntaLoader().cargarPreguntas();
        preguntaConocida = todasLasPreguntas.stream()
                .filter(p -> p.getId() == 1001)
                .findFirst()
                .orElseThrow(() -> new IllegalStateException("Pregunta 1001 no encontrada"));
    }

    @Test
    @DisplayName("getId() retorna el identificador correcto")
    void getIdRetornaValorCorrecto() {
        assertEquals(1001, preguntaConocida.getId());
    }

    @Test
    @DisplayName("getNivel() retorna el nivel correcto")
    void getNivelRetornaNivelCorrecto() {
        assertEquals(Nivel.BASICO, preguntaConocida.getNivel());
    }

    @Test
    @DisplayName("getTema() no es nulo ni vacío")
    void getTemaNoEsNuloNiVacio() {
        assertNotNull(preguntaConocida.getTema());
        assertFalse(preguntaConocida.getTema().isBlank());
    }

    @Test
    @DisplayName("getEnunciado() no es nulo ni vacío")
    void getEnunciadoNoEsNuloNiVacio() {
        assertNotNull(preguntaConocida.getEnunciado());
        assertFalse(preguntaConocida.getEnunciado().isBlank());
    }

    @Test
    @DisplayName("getOpciones() retorna exactamente 4 opciones")
    void getOpcionesRetornaCuatroElementos() {
        assertNotNull(preguntaConocida.getOpciones());
        assertEquals(4, preguntaConocida.getOpciones().size());
    }

    @Test
    @DisplayName("getCorrecta() está en el rango válido [0, 3]")
    void getCorrectaEstaEnRangoValido() {
        int correcta = preguntaConocida.getCorrecta();
        assertTrue(correcta >= 0 && correcta <= 3,
                "El índice de la respuesta correcta debe estar entre 0 y 3, era: " + correcta);
    }

    @Test
    @DisplayName("getPista() no es nula ni vacía")
    void getPistaNoEsNulaNiVacia() {
        assertNotNull(preguntaConocida.getPista());
        assertFalse(preguntaConocida.getPista().isBlank());
    }

    @Test
    @DisplayName("Todas las preguntas tienen identificadores únicos")
    void todosLosIdssonUnicos() {
        long distinct = todasLasPreguntas.stream()
                .mapToInt(Pregunta::getId)
                .distinct()
                .count();
        assertEquals(todasLasPreguntas.size(), distinct,
                "Se encontraron identificadores duplicados en el banco de preguntas");
    }

    @Test
    @DisplayName("Ninguna pregunta tiene un enunciado nulo o vacío")
    void ningunaPreguntaTieneEnunciadoVacio() {
        todasLasPreguntas.forEach(p ->
                assertFalse(p.getEnunciado() == null || p.getEnunciado().isBlank(),
                        "Pregunta " + p.getId() + " tiene enunciado inválido"));
    }

    @Test
    @DisplayName("Ninguna pregunta tiene un nivel nulo")
    void ningunaPreguntaTieneNivelNulo() {
        todasLasPreguntas.forEach(p ->
                assertNotNull(p.getNivel(),
                        "Pregunta " + p.getId() + " tiene nivel nulo"));
    }
}
