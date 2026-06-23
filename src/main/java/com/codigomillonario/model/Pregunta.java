package com.codigomillonario.model;

import java.util.List;

/**
 * Representa una pregunta del banco de preguntas de Código Millonario.
 *
 * <p>Cada pregunta contiene un enunciado, un fragmento de código opcional,
 * cuatro opciones de respuesta, el índice de la respuesta correcta, una pista
 * para el comodín Tutor, y metadatos de clasificación (nivel y tema).</p>
 *
 * <p>Las instancias son deserializadas desde el archivo {@code preguntas.json}
 * mediante Jackson, por lo que los nombres de los campos deben coincidir con
 * las claves del JSON.</p>
 */
public class Pregunta {

    /** Identificador único de la pregunta. */
    private int id;

    /** Nivel de dificultad al que pertenece la pregunta. */
    private Nivel nivel;

    /** Tema o categoría temática de la pregunta (ej. "Arrays", "POO"). */
    private String tema;

    /** Texto principal de la pregunta que se muestra al jugador. */
    private String enunciado;

    /**
     * Fragmento de código Java asociado a la pregunta.
     * Puede ser {@code null} o cadena vacía si la pregunta no requiere código.
     */
    private String codigo;

    /**
     * Lista de exactamente cuatro opciones de respuesta.
     * El orden corresponde a las opciones A, B, C y D en la vista.
     */
    private List<String> opciones;

    /**
     * Índice base-0 de la opción correcta dentro de {@link #opciones}.
     * Valores válidos: 0 (A), 1 (B), 2 (C), 3 (D).
     */
    private int correcta;

    /** Pista breve que se muestra cuando el jugador usa el comodín Tutor. */
    private String pista;

    /**
     * Constructor sin argumentos requerido por Jackson para la deserialización JSON.
     */
    public Pregunta() {
    }

    /**
     * Retorna el identificador único de la pregunta.
     *
     * @return identificador de la pregunta
     */
    public int getId() {
        return id;
    }

    /**
     * Retorna el nivel de dificultad de la pregunta.
     *
     * @return nivel {@link Nivel#BASICO}, {@link Nivel#INTERMEDIO} o {@link Nivel#AVANZADO}
     */
    public Nivel getNivel() {
        return nivel;
    }

    /**
     * Retorna el tema o categoría temática de la pregunta.
     *
     * @return nombre del tema
     */
    public String getTema() {
        return tema;
    }

    /**
     * Retorna el enunciado o texto principal de la pregunta.
     *
     * @return texto del enunciado
     */
    public String getEnunciado() {
        return enunciado;
    }

    /**
     * Retorna el fragmento de código Java asociado a la pregunta.
     *
     * @return código fuente como cadena de texto, o {@code null} si no aplica
     */
    public String getCodigo() {
        return codigo;
    }

    /**
     * Retorna la lista de opciones de respuesta.
     *
     * @return lista de cuatro cadenas en orden A, B, C, D
     */
    public List<String> getOpciones() {
        return opciones;
    }

    /**
     * Retorna el índice base-0 de la respuesta correcta.
     *
     * @return índice de la opción correcta (0–3)
     */
    public int getCorrecta() {
        return correcta;
    }

    /**
     * Retorna la pista asociada a la pregunta para el comodín Tutor.
     *
     * @return texto de la pista
     */
    public String getPista() {
        return pista;
    }
}
