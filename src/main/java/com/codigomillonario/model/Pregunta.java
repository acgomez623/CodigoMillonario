package com.codigomillonario.model;

/**
 * Representa la estructura base de una pregunta de la trivia académica.
 * * @author Alejandro Giraldo Guzman
 * @author Angie Carolina Gomez Garces
 * @author Fabian Camilo Guasca
 * @version 1.0
 */
public class Pregunta {

    private String enunciado;
    private String codigoAnalisis;
    private String[] opciones;
    private int indiceCorrecto;
    private int dificultad;

    /**
     * Constructor completo para modelar una pregunta del juego.
     * * @param enunciado Texto descriptivo de la pregunta.
     * @param codigoAnalisis Fragmento de código Java asociado.
     * @param opciones Arreglo con las cuatro opciones de respuesta.
     * @param indiceCorrecto Posición de la opción verdadera (0-3).
     * @param dificultad Escala del nivel de complejidad de la pregunta.
     */
    public Pregunta(String enunciado, String codigoAnalisis, String[] opciones, int indiceCorrecto, int dificultad) {
        this.enunciado = enunciado;
        this.codigoAnalisis = codigoAnalisis;
        this.opciones = opciones;
        this.indiceCorrecto = indiceCorrecto;
        this.dificultad = dificultad;
    }

    /**
     * Compara el índice seleccionado con el índice real de la respuesta correcta.
     * * @param indiceElegido Valor numérico de la selección del usuario.
     * @return true si coincide con el índice correcto, false si falla.
     */
    public boolean verificarRespuesta(int indiceElegido) {
        return this.indiceCorrecto == indiceElegido;
    }

    /**
     * Obtiene el enunciado textual de la pregunta.
     * @return String del enunciado.
     */
    public String getEnunciado() { return enunciado; }

    /**
     * Obtiene el bloque de código de análisis relacionado.
     * @return String con el código.
     */
    public String getCodigoAnalisis() { return codigoAnalisis; }

    /**
     * Obtiene el listado completo de opciones de respuesta.
     * @return Arreglo de Strings de opciones.
     */
    public String[] getOpciones() { return opciones; }

    /**
     * Obtiene la posición correcta dentro del arreglo.
     * @return int del índice correcto.
     */
    public int getIndiceCorrecto() { return indiceCorrecto; }

    /**
     * Obtiene el nivel de dificultad asignado a esta pregunta.
     * @return int indicando la escala de dificultad.
     */
    public int getDificultad() { return dificultad; }
}