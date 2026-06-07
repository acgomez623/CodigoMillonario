package com.codigomillonario.service;

import com.codigomillonario.model.ConfiguracionJuego;
import com.codigomillonario.model.Nivel;
import com.codigomillonario.model.Pregunta;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;

public class JuegoService {

    private final List<Pregunta> bancoPreguntas;
    private final List<Pregunta> preguntasPartida;

    private int indiceActual;

    private int usos5050Disponibles =
            ConfiguracionJuego.COMODINES_5050;

    private int usosTutorDisponibles =
            ConfiguracionJuego.COMODINES_TUTOR;

    private int saltosDisponibles =
            ConfiguracionJuego.SALTOS_DISPONIBLES;

    private int puntaje = 0;

    private int ultimoPuntoSeguro = 0;

    public JuegoService() {

        PreguntaLoader loader =
                new PreguntaLoader();

        // Banco completo cargado desde el JSON
        bancoPreguntas =
                loader.cargarPreguntas();

        // Selección de preguntas para la partida
        preguntasPartida =
                generarPartida(
                        bancoPreguntas
                );

        indiceActual = 0;

        System.out.println("=== PARTIDA GENERADA ===");

        preguntasPartida.forEach(
                p -> System.out.println(
                        p.getId()
                                + " - "
                                + p.getNivel()
                                + " - "
                                + p.getTema()
                )
        );
    }

    private List<Pregunta> generarPartida(
            List<Pregunta> banco) {

        List<Pregunta> resultado =
                new ArrayList<>();

        agregarPreguntasPorNivel(
                banco,
                resultado,
                Nivel.BASICO,
                ConfiguracionJuego.PREGUNTAS_BASICAS
        );

        agregarPreguntasPorNivel(
                banco,
                resultado,
                Nivel.INTERMEDIO,
                ConfiguracionJuego.PREGUNTAS_INTERMEDIAS
        );

        agregarPreguntasPorNivel(
                banco,
                resultado,
                Nivel.AVANZADO,
                ConfiguracionJuego.PREGUNTAS_AVANZADAS
        );

        return resultado;
    }

    private void agregarPreguntasPorNivel(
            List<Pregunta> banco,
            List<Pregunta> resultado,
            Nivel nivel,
            int cantidad) {

        List<Pregunta> preguntasNivel =
                banco.stream()
                        .filter(p ->
                                p.getNivel() == nivel)
                        .toList();

        List<Pregunta> copia =
                new ArrayList<>(preguntasNivel);

        Collections.shuffle(copia);

        resultado.addAll(
                copia.subList(
                        0,
                        Math.min(
                                cantidad,
                                copia.size()
                        )
                )
        );
    }

    public Pregunta obtenerPreguntaActual() {

        return preguntasPartida.get(
                indiceActual
        );
    }

    public boolean validarRespuesta(int opcion) {

        Pregunta actual =
                obtenerPreguntaActual();

        boolean correcta =
                opcion ==
                        actual.getCorrecta();

        if (correcta) {

            puntaje +=
                    ConfiguracionJuego.PUNTAJE_POR_ACIERTO;

            actualizarPuntoSeguro();
        }

        return correcta;
    }

    public boolean siguientePregunta() {

        if (indiceActual <
                preguntasPartida.size() - 1) {

            indiceActual++;

            return true;
        }

        return false;
    }

    public int getIndiceActual() {
        return indiceActual;
    }

    public int getTotalPreguntas() {
        return preguntasPartida.size();
    }

    public boolean puedeUsar5050() {
        return usos5050Disponibles > 0;
    }

    public void consumir5050() {
        usos5050Disponibles--;
    }

    public int getUsos5050Disponibles() {
        return usos5050Disponibles;
    }

    public List<Integer> obtenerOpcionesEliminar5050() {

        Pregunta pregunta =
                obtenerPreguntaActual();

        int correcta =
                pregunta.getCorrecta();

        List<Integer> incorrectas =
                new ArrayList<>();

        for (int i = 0; i < 4; i++) {

            if (i != correcta) {
                incorrectas.add(i);
            }
        }

        Collections.shuffle(incorrectas);

        return incorrectas.subList(0, 2);
    }

    public boolean puedeUsarTutor() {
        return usosTutorDisponibles > 0;
    }

    public void consumirTutor() {
        usosTutorDisponibles--;
    }

    public int getUsosTutorDisponibles() {
        return usosTutorDisponibles;
    }

    public String obtenerPistaActual() {

        return obtenerPreguntaActual()
                .getPista();
    }

    public boolean puedeSaltar() {
        return saltosDisponibles > 0;
    }

    public void consumirSalto() {
        saltosDisponibles--;
    }

    public int getSaltosDisponibles() {
        return saltosDisponibles;
    }

    public Pregunta saltarPregunta() {

        Pregunta actual =
                obtenerPreguntaActual();

        List<Pregunta> candidatas =
                bancoPreguntas.stream()
                        .filter(p ->
                                p.getNivel() ==
                                        actual.getNivel())
                        .filter(p ->
                                p.getId() !=
                                        actual.getId())
                        .filter(p ->
                                preguntasPartida.stream()
                                        .noneMatch(
                                                usada ->
                                                        usada.getId()
                                                                == p.getId()))
                        .toList();

        if (candidatas.isEmpty()) {
            return actual;
        }

        Random random = new Random();

        Pregunta nueva =
                candidatas.get(
                        random.nextInt(
                                candidatas.size()
                        )
                );

        preguntasPartida.set(
                indiceActual,
                nueva
        );

        return nueva;
    }

    public int getPuntaje() {
        return puntaje;
    }

    public int getUltimoPuntoSeguro() {
        return ultimoPuntoSeguro;
    }

    private void actualizarPuntoSeguro() {

        int preguntaActual =
                indiceActual + 1;

        if (preguntaActual ==
                ConfiguracionJuego.PUNTO_SEGURO_1) {

            ultimoPuntoSeguro =
                    ConfiguracionJuego.PUNTO_SEGURO_1;
        }

        if (preguntaActual ==
                ConfiguracionJuego.PUNTO_SEGURO_2) {

            ultimoPuntoSeguro =
                    ConfiguracionJuego.PUNTO_SEGURO_2;
        }
    }
}