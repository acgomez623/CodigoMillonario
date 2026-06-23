package com.codigomillonario.model;

/**
 * Constantes globales de configuración del juego Código Millonario.
 *
 * <p>Esta clase no puede instanciarse; actúa como contenedor de constantes
 * que definen las reglas de la partida: número de preguntas por nivel,
 * tiempo límite, comodines disponibles, puntos de seguridad y puntaje.</p>
 */
public class ConfiguracionJuego {

    /** Número de preguntas del nivel básico por partida. */
    public static final int PREGUNTAS_BASICAS = 5;

    /** Número de preguntas del nivel intermedio por partida. */
    public static final int PREGUNTAS_INTERMEDIAS = 5;

    /** Número de preguntas del nivel avanzado por partida. */
    public static final int PREGUNTAS_AVANZADAS = 5;

    /** Segundos disponibles para responder cada pregunta. */
    public static final int TIEMPO_POR_PREGUNTA = 60;

    /** Número de veces que el jugador puede saltar una pregunta. */
    public static final int SALTOS_DISPONIBLES = 3;

    /** Número de usos del comodín 50/50 por partida. */
    public static final int COMODINES_5050 = 1;

    /** Número de usos del comodín Tutor por partida. */
    public static final int COMODINES_TUTOR = 1;

    /** Número de pregunta que representa el primer punto de seguridad. */
    public static final int PUNTO_SEGURO_1 = 5;

    /** Número de pregunta que representa el segundo punto de seguridad. */
    public static final int PUNTO_SEGURO_2 = 10;

    /** Puntos que se suman al puntaje por cada respuesta correcta. */
    public static final int PUNTAJE_POR_ACIERTO = 100;

    /** Constructor privado para impedir la instanciación de esta clase utilitaria. */
    private ConfiguracionJuego() {
    }
}
