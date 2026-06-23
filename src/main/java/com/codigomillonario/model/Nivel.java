package com.codigomillonario.model;

/**
 * Representa los niveles de dificultad de las preguntas del juego.
 *
 * <p>Las preguntas se clasifican en tres niveles progresivos que
 * determinan su posición dentro de la partida:
 * primero las básicas, luego las intermedias y finalmente las avanzadas.</p>
 */
public enum Nivel {

    /** Nivel de dificultad baja; corresponde a las preguntas 1–5. */
    BASICO,

    /** Nivel de dificultad media; corresponde a las preguntas 6–10. */
    INTERMEDIO,

    /** Nivel de dificultad alta; corresponde a las preguntas 11–15. */
    AVANZADO
}
