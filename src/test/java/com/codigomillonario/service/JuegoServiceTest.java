package com.codigomillonario.service;

import com.codigomillonario.model.ConfiguracionJuego;
import com.codigomillonario.model.Nivel;
import com.codigomillonario.model.Pregunta;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("JuegoService — lógica central del juego")
class JuegoServiceTest {

    private JuegoService juego;

    @BeforeEach
    void nuevaPartida() {
        juego = new JuegoService();
    }

    // =========================================================
    // Estado inicial
    // =========================================================

    @Test
    @DisplayName("Al iniciar, el total de preguntas de la partida es 15")
    void totalPreguntasEsQuince() {
        assertEquals(15, juego.getTotalPreguntas());
    }

    @Test
    @DisplayName("Al iniciar, el índice actual es 0")
    void indiceInicialEsCero() {
        assertEquals(0, juego.getIndiceActual());
    }

    @Test
    @DisplayName("Al iniciar, el puntaje es 0")
    void puntajeInicialEsCero() {
        assertEquals(0, juego.getPuntaje());
    }

    @Test
    @DisplayName("Al iniciar, el último punto seguro es 0")
    void ultimoPuntoSeguroInicialEsCero() {
        assertEquals(0, juego.getUltimoPuntoSeguro());
    }

    // =========================================================
    // obtenerPreguntaActual
    // =========================================================

    @Test
    @DisplayName("obtenerPreguntaActual() no retorna null")
    void preguntaActualNoEsNula() {
        assertNotNull(juego.obtenerPreguntaActual());
    }

    @Test
    @DisplayName("Las 5 primeras preguntas son de nivel BASICO")
    void primeras5PreguntasSonBasicas() {
        for (int i = 0; i < ConfiguracionJuego.PREGUNTAS_BASICAS; i++) {
            assertEquals(Nivel.BASICO, juego.obtenerPreguntaActual().getNivel(),
                    "La pregunta " + (i + 1) + " debería ser de nivel BASICO");
            if (i < ConfiguracionJuego.PREGUNTAS_BASICAS - 1) {
                juego.siguientePregunta();
            }
        }
    }

    @Test
    @DisplayName("Las preguntas 6–10 son de nivel INTERMEDIO")
    void preguntas6a10SonIntermedias() {
        for (int i = 0; i < ConfiguracionJuego.PREGUNTAS_BASICAS; i++) {
            juego.siguientePregunta();
        }
        for (int i = 0; i < ConfiguracionJuego.PREGUNTAS_INTERMEDIAS; i++) {
            assertEquals(Nivel.INTERMEDIO, juego.obtenerPreguntaActual().getNivel(),
                    "La pregunta " + (ConfiguracionJuego.PREGUNTAS_BASICAS + i + 1) + " debería ser INTERMEDIO");
            if (i < ConfiguracionJuego.PREGUNTAS_INTERMEDIAS - 1) {
                juego.siguientePregunta();
            }
        }
    }

    @Test
    @DisplayName("Las preguntas 11–15 son de nivel AVANZADO")
    void preguntas11a15SonAvanzadas() {
        for (int i = 0; i < ConfiguracionJuego.PREGUNTAS_BASICAS + ConfiguracionJuego.PREGUNTAS_INTERMEDIAS; i++) {
            juego.siguientePregunta();
        }
        for (int i = 0; i < ConfiguracionJuego.PREGUNTAS_AVANZADAS; i++) {
            assertEquals(Nivel.AVANZADO, juego.obtenerPreguntaActual().getNivel(),
                    "La pregunta " + (10 + i + 1) + " debería ser de nivel AVANZADO");
            if (i < ConfiguracionJuego.PREGUNTAS_AVANZADAS - 1) {
                juego.siguientePregunta();
            }
        }
    }

    // =========================================================
    // validarRespuesta
    // =========================================================

    @Test
    @DisplayName("Respuesta correcta retorna true")
    void respuestaCorrectaRetornaTrue() {
        int correcta = juego.obtenerPreguntaActual().getCorrecta();
        assertTrue(juego.validarRespuesta(correcta));
    }

    @Test
    @DisplayName("Respuesta incorrecta retorna false")
    void respuestaIncorrectaRetornaFalse() {
        int correcta = juego.obtenerPreguntaActual().getCorrecta();
        int incorrecta = (correcta + 1) % 4;
        assertFalse(juego.validarRespuesta(incorrecta));
    }

    @Test
    @DisplayName("Respuesta correcta incrementa el puntaje en 100")
    void respuestaCorrectaIncrementaPuntajeEn100() {
        int correcta = juego.obtenerPreguntaActual().getCorrecta();
        juego.validarRespuesta(correcta);
        assertEquals(ConfiguracionJuego.PUNTAJE_POR_ACIERTO, juego.getPuntaje());
    }

    @Test
    @DisplayName("Respuesta incorrecta no modifica el puntaje")
    void respuestaIncorrectaNoModificaPuntaje() {
        int correcta = juego.obtenerPreguntaActual().getCorrecta();
        juego.validarRespuesta((correcta + 1) % 4);
        assertEquals(0, juego.getPuntaje());
    }

    @Test
    @DisplayName("Tres respuestas correctas consecutivas acumulan 300 puntos")
    void tresCorrectasAcumulan300Puntos() {
        for (int i = 0; i < 3; i++) {
            juego.validarRespuesta(juego.obtenerPreguntaActual().getCorrecta());
            juego.siguientePregunta();
        }
        assertEquals(300, juego.getPuntaje());
    }

    // =========================================================
    // siguientePregunta
    // =========================================================

    @Test
    @DisplayName("siguientePregunta() retorna true cuando hay más preguntas")
    void siguientePreguntaRetornaTrueSiNoEsUltima() {
        assertTrue(juego.siguientePregunta());
    }

    @Test
    @DisplayName("siguientePregunta() incrementa el índice actual en 1")
    void siguientePreguntaIncrementaIndice() {
        juego.siguientePregunta();
        assertEquals(1, juego.getIndiceActual());
    }

    @Test
    @DisplayName("siguientePregunta() retorna false al estar en la última pregunta")
    void siguientePreguntaRetornaFalseEnUltima() {
        for (int i = 0; i < 14; i++) {
            juego.siguientePregunta();
        }
        assertFalse(juego.siguientePregunta());
    }

    @Test
    @DisplayName("El índice no supera el total de preguntas menos 1")
    void indiceNuncaSuperaElMaximo() {
        for (int i = 0; i < 20; i++) {
            juego.siguientePregunta();
        }
        assertTrue(juego.getIndiceActual() <= juego.getTotalPreguntas() - 1);
    }

    // =========================================================
    // Puntos de seguridad
    // =========================================================

    @Test
    @DisplayName("Se registra el punto seguro 5 al responder correctamente la pregunta 5")
    void puntoSeguro1AlResponderCorrectamentePregunta5() {
        for (int i = 0; i < 4; i++) {
            juego.validarRespuesta(juego.obtenerPreguntaActual().getCorrecta());
            juego.siguientePregunta();
        }
        juego.validarRespuesta(juego.obtenerPreguntaActual().getCorrecta());
        assertEquals(ConfiguracionJuego.PUNTO_SEGURO_1, juego.getUltimoPuntoSeguro());
    }

    @Test
    @DisplayName("El punto seguro 5 no se registra si la respuesta 5 es incorrecta")
    void puntoSeguro1NoSeRegistraSiRespuesta5EsIncorrecta() {
        for (int i = 0; i < 4; i++) {
            juego.validarRespuesta(juego.obtenerPreguntaActual().getCorrecta());
            juego.siguientePregunta();
        }
        int correcta = juego.obtenerPreguntaActual().getCorrecta();
        juego.validarRespuesta((correcta + 1) % 4);
        assertEquals(0, juego.getUltimoPuntoSeguro());
    }

    @Test
    @DisplayName("Se registra el punto seguro 10 al responder correctamente la pregunta 10")
    void puntoSeguro2AlResponderCorrectamentePregunta10() {
        for (int i = 0; i < 9; i++) {
            juego.validarRespuesta(juego.obtenerPreguntaActual().getCorrecta());
            juego.siguientePregunta();
        }
        juego.validarRespuesta(juego.obtenerPreguntaActual().getCorrecta());
        assertEquals(ConfiguracionJuego.PUNTO_SEGURO_2, juego.getUltimoPuntoSeguro());
    }

    @Test
    @DisplayName("El punto seguro no retrocede si se falla después del punto seguro 5")
    void puntoSeguroNoRetrocedeTrasError() {
        for (int i = 0; i < 4; i++) {
            juego.validarRespuesta(juego.obtenerPreguntaActual().getCorrecta());
            juego.siguientePregunta();
        }
        juego.validarRespuesta(juego.obtenerPreguntaActual().getCorrecta());
        juego.siguientePregunta();
        int correcta = juego.obtenerPreguntaActual().getCorrecta();
        juego.validarRespuesta((correcta + 1) % 4);
        assertEquals(ConfiguracionJuego.PUNTO_SEGURO_1, juego.getUltimoPuntoSeguro(),
                "El punto seguro no debe retroceder tras una respuesta incorrecta");
    }

    // =========================================================
    // Comodín 50/50
    // =========================================================

    @Test
    @DisplayName("Al iniciar, puedeUsar5050() retorna true")
    void puedeUsar5050InicialmenteEsTrue() {
        assertTrue(juego.puedeUsar5050());
    }

    @Test
    @DisplayName("Al iniciar, getUsos5050Disponibles() es 1")
    void usos5050InicialmenteEsUno() {
        assertEquals(1, juego.getUsos5050Disponibles());
    }

    @Test
    @DisplayName("consumir5050() reduce el contador de usos en 1")
    void consumir5050ReduceContador() {
        juego.consumir5050();
        assertEquals(0, juego.getUsos5050Disponibles());
    }

    @Test
    @DisplayName("Tras consumir5050(), puedeUsar5050() retorna false")
    void trasDConsumir5050NoPuedeUsarlo() {
        juego.consumir5050();
        assertFalse(juego.puedeUsar5050());
    }

    @Test
    @DisplayName("obtenerOpcionesEliminar5050() retorna exactamente 2 índices")
    void opciones5050RetornaDosIndices() {
        List<Integer> opciones = juego.obtenerOpcionesEliminar5050();
        assertEquals(2, opciones.size());
    }

    @Test
    @DisplayName("obtenerOpcionesEliminar5050() no incluye el índice de la respuesta correcta")
    void opciones5050NoIncluyenRespuestaCorrecta() {
        int correcta = juego.obtenerPreguntaActual().getCorrecta();
        List<Integer> opciones = juego.obtenerOpcionesEliminar5050();
        assertFalse(opciones.contains(correcta),
                "Las opciones eliminadas por 50/50 no deben contener la respuesta correcta (índice " + correcta + ")");
    }

    @Test
    @DisplayName("obtenerOpcionesEliminar5050() retorna índices únicos")
    void opciones5050SonUnicas() {
        List<Integer> opciones = juego.obtenerOpcionesEliminar5050();
        long distintas = opciones.stream().distinct().count();
        assertEquals(2, distintas, "Los índices retornados por 50/50 deben ser distintos entre sí");
    }

    // =========================================================
    // Comodín Tutor
    // =========================================================

    @Test
    @DisplayName("Al iniciar, puedeUsarTutor() retorna true")
    void puedeUsarTutorInicialmenteEsTrue() {
        assertTrue(juego.puedeUsarTutor());
    }

    @Test
    @DisplayName("Al iniciar, getUsosTutorDisponibles() es 1")
    void usosTutorInicialmenteEsUno() {
        assertEquals(1, juego.getUsosTutorDisponibles());
    }

    @Test
    @DisplayName("consumirTutor() reduce el contador de usos en 1")
    void consumirTutorReduceContador() {
        juego.consumirTutor();
        assertEquals(0, juego.getUsosTutorDisponibles());
    }

    @Test
    @DisplayName("Tras consumirTutor(), puedeUsarTutor() retorna false")
    void trasConsumiTutorNoPuedeUsarlo() {
        juego.consumirTutor();
        assertFalse(juego.puedeUsarTutor());
    }

    @Test
    @DisplayName("obtenerPistaActual() retorna texto no nulo ni vacío")
    void pistaActualNoEsNulaNiVacia() {
        String pista = juego.obtenerPistaActual();
        assertNotNull(pista);
        assertFalse(pista.isBlank(), "La pista del comodín Tutor no debe estar vacía");
    }

    // =========================================================
    // Saltar pregunta
    // =========================================================

    @Test
    @DisplayName("Al iniciar, puedeSaltar() retorna true")
    void puedeSaltarInicialmenteEsTrue() {
        assertTrue(juego.puedeSaltar());
    }

    @Test
    @DisplayName("Al iniciar, getSaltosDisponibles() es 3")
    void saltosDisponiblesInicialmenteEsTres() {
        assertEquals(3, juego.getSaltosDisponibles());
    }

    @Test
    @DisplayName("consumirSalto() reduce el contador de saltos en 1")
    void consumirSaltoReduceContador() {
        juego.consumirSalto();
        assertEquals(2, juego.getSaltosDisponibles());
    }

    @Test
    @DisplayName("Tras 3 consumirSalto(), puedeSaltar() retorna false")
    void trasTresSaltosNoPuedeSaltar() {
        juego.consumirSalto();
        juego.consumirSalto();
        juego.consumirSalto();
        assertFalse(juego.puedeSaltar());
    }

    @Test
    @DisplayName("saltarPregunta() no retorna null")
    void saltarPreguntaNoRetornaNull() {
        assertNotNull(juego.saltarPregunta());
    }

    @Test
    @DisplayName("saltarPregunta() retorna una pregunta del mismo nivel que la actual")
    void saltarPreguntaRetornaMismoNivel() {
        Nivel nivelOriginal = juego.obtenerPreguntaActual().getNivel();
        Pregunta nueva = juego.saltarPregunta();
        assertEquals(nivelOriginal, nueva.getNivel(),
                "La pregunta de reemplazo debe ser del mismo nivel que la original");
    }

    @Test
    @DisplayName("saltarPregunta() cambia la pregunta actual en la partida")
    void saltarPreguntaCambiaLaPreguntaActual() {
        Pregunta antes = juego.obtenerPreguntaActual();
        juego.saltarPregunta();
        Pregunta despues = juego.obtenerPreguntaActual();
        assertNotEquals(antes.getId(), despues.getId(),
                "Tras saltar, la pregunta actual debe ser distinta (asume banco con candidatas disponibles)");
    }

    @Test
    @DisplayName("El total de preguntas no cambia tras saltar")
    void totalPreguntasNoVariaTrasUnSalto() {
        juego.saltarPregunta();
        assertEquals(15, juego.getTotalPreguntas());
    }
}
