package com.codigomillonario.model;

import java.util.List;

public class Pregunta {

    private int id;
    private Nivel nivel;
    private String tema;
    private String enunciado;
    private String codigo;
    private List<String> opciones;
    private int correcta;
    private String pista;

    public Pregunta() {
    }

    public int getId() {
        return id;
    }

    public Nivel getNivel() {
        return nivel;
    }

    public String getTema() {
        return tema;
    }

    public String getEnunciado() {
        return enunciado;
    }

    public String getCodigo() {
        return codigo;
    }

    public List<String> getOpciones() {
        return opciones;
    }

    public int getCorrecta() {
        return correcta;
    }

    public String getPista() {
        return pista;
    }
}