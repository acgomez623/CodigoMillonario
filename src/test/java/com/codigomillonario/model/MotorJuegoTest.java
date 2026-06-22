package com.codigomillonario.model;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.ArrayList;
import java.util.List;

/**
 * Suite de pruebas unitarias automatizadas bajo JUnit 5 encargada de validar la robustez 
 * matemática, el flujo lógico de estados y la consistencia operacional del Motor del Juego.
 * <p>
 * Evalúa los escenarios de inicialización, flujos exitosos de respuestas, detención 
 * del progreso ante fallos y la lógica matemática detrás del cálculo de los hitos económicos.
 * </p>
 * * @see MotorJuego
 */
public class MotorJuegoTest {

    private MotorJuego motor;
    private List<Pregunta> bancoPrueba;

    /**
     * Constructor explícito por defecto exigido por el estándar de documentación Javadoc
     * para inicializar la suite de pruebas funcionales de la lógica del juego.
     */
    public MotorJuegoTest() {
        // Constructor por defecto para cumplir con las buenas prácticas de documentación
    }

    /**
     * Configura el entorno de pruebas (fixture) antes de la ejecución de cada método test.
     * Genera de forma automatizada un banco simulado de 15 preguntas controladas e inyecta 
     * el componente en la instancia del MotorJuego.
     */
    @BeforeEach
    public void setUp() {
        bancoPrueba = new ArrayList<>();
        String[] opcionesSimuladas = {"Falso", "Correcto", "Falso", "Falso"};

        for (int i = 0; i < 15; i++) {
            bancoPrueba.add(new Pregunta("Pregunta de prueba " + i, "// código", opcionesSimuladas, 1, 1));
        }
        motor = new MotorJuego(bancoPrueba);
    }

    /**
     * Valida el escenario de arranque del juego, verificando que el nivel inicial 
     * se asigne obligatoriamente en 1 y que los comodines se reporten como no consumidos.
     */
    @Test
    public void testInicializacionCorrectaDePartida() {
        assertEquals(1, motor.getNivelActual(), "La partida debe arrancar mandatoriamente en el nivel 1.");
        assertFalse(motor.isComodin5050Usado(), "El comodín 50:50 debe estar limpio al inicio.");
    }

    /**
     * Evalúa el comportamiento del sistema cuando el participante acierta la respuesta,
     * comprobando que el indicador del juego progrese linealmente al siguiente nivel.
     */
    @Test
    public void testAciertoDeRespuestaAvanzaNivel() {
        boolean respuestaProcesada = motor.registrarRespuestaJugador(1); 
        assertTrue(respuestaProcesada);
        assertEquals(2, motor.getNivelActual(), "El nivel debió cambiar al estado 2.");
    }

    /**
     * Verifica la rutina de contención de fallas del motor, asegurando que si el usuario 
     * elige una respuesta errónea, el juego no altere su estado ni le permita seguir subiendo de nivel.
     */
    @Test
    public void testFalloDeRespuestaFrenaProgreso() {
        boolean respuestaProcesada = motor.registrarRespuestaJugador(0); 
        assertFalse(respuestaProcesada);
        assertEquals(1, motor.getNivelActual(), "El nivel no debió avanzar al fallar.");
    }

    /**
     * Comprueba el algoritmo matemático de recompensas acumuladas y zonas seguras, 
     * validando que al superar las primeras 5 rondas, se retorne el monto mínimo garantizado.
     */
    @Test
    public void testZonasSegurasHitoNivelCinco() {
        for (int i = 0; i < 5; i++) {
            motor.registrarRespuestaJugador(1);
        }
        assertEquals(6, motor.getNivelActual());
        assertEquals(10000, motor.calcularPuntajeGarantizado(), "Superado el nivel 5 debe asegurar 10.000 puntos.");
    }
}