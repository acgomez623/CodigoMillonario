package com.codigomillonario.controller;

import com.codigomillonario.model.ConfiguracionJuego;
import com.codigomillonario.model.Pregunta;
import com.codigomillonario.service.JuegoService;
import com.codigomillonario.view.JuegoView;
import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.application.Platform;
import javafx.scene.control.Alert;
import javafx.util.Duration;

import java.util.List;

public class JuegoController {

    private final JuegoView vista;
    private final JuegoService juego;

    private Timeline timeline;

    private int tiempoRestante;

    public JuegoController(
            JuegoView vista,
            JuegoService juego) {

        this.vista = vista;
        this.juego = juego;

        inicializar();

        vista.btn5050.setText(
                "50/50 (" +
                        juego.getUsos5050Disponibles() +
                        ")"
        );

        vista.btnTutor.setText(
                "Tutor (" +
                        juego.getUsosTutorDisponibles() +
                        ")"
        );

        vista.btnSaltar.setText(
                "Saltar (" +
                        juego.getSaltosDisponibles() +
                        ")"
        );
    }

    private void inicializar() {

        vista.cargarNiveles();

        vista.cargarPregunta(
                juego.obtenerPreguntaActual()
        );

        vista.actualizarNivelActual(
                juego.getIndiceActual() + 1,
                juego.getTotalPreguntas()
        );

        vista.actualizarPuntaje(
                juego.getPuntaje()
        );

        vista.cargarNiveles();

        vista.actualizarArbol(
                juego.getIndiceActual() + 1,
                juego.getTotalPreguntas()
        );

        iniciarTemporizador();

        configurarEventos();
    }



    private void configurarEventos() {

        vista.btnA.setOnAction(
                e -> responder(0)
        );

        vista.btnB.setOnAction(
                e -> responder(1)
        );

        vista.btnC.setOnAction(
                e -> responder(2)
        );

        vista.btnD.setOnAction(
                e -> responder(3)
        );

        vista.btn5050.setOnAction(
                e -> usar5050()
        );

        vista.btnTutor.setOnAction(
                e -> usarTutor()
        );

        vista.btnSaltar.setOnAction(
                e -> usarSaltar()
        );
    }

    private void responder(int opcion) {

        boolean correcta =
                juego.validarRespuesta(opcion);

        Alert alert =
                new Alert(Alert.AlertType.INFORMATION);

        if (correcta) {

            vista.actualizarPuntaje(
                    juego.getPuntaje()
            );

            alert.setContentText(
                    "¡Respuesta correcta!"
            );

            alert.showAndWait();

            boolean hayMas =
                    juego.siguientePregunta();

            if (hayMas) {

                vista.cargarPregunta(
                        juego.obtenerPreguntaActual()
                );

                vista.actualizarNivelActual(
                        juego.getIndiceActual() + 1,
                        juego.getTotalPreguntas()
                );

                vista.actualizarArbol(
                        juego.getIndiceActual() + 1,
                        juego.getTotalPreguntas()
                );

                iniciarTemporizador();

            } else {

                Alert fin =
                        new Alert(
                                Alert.AlertType.INFORMATION
                        );

                fin.setHeaderText(
                        "¡Felicitaciones!"
                );

                fin.setContentText(
                        "Has completado Código Millonario.\n\n"
                                + "Puntaje final: "
                                + juego.getPuntaje()
                );

                fin.showAndWait();
            }

        } else {

            alert.setHeaderText(
                    "Fin del juego"
            );

            alert.setContentText(
                    "Puntaje obtenido: "
                            + juego.getPuntaje()
                            + "\n\n"
                            + "Último punto seguro: "
                            + juego.getUltimoPuntoSeguro()
            );

            alert.showAndWait();
        }
    }

    private void usar5050() {

        if (!juego.puedeUsar5050()) {

            Alert alert =
                    new Alert(
                            Alert.AlertType.INFORMATION
                    );

            alert.setContentText(
                    "Ya utilizaste el comodín 50/50."
            );

            alert.show();

            return;
        }

        juego.consumir5050();

        List<Integer> eliminar =
                juego.obtenerOpcionesEliminar5050();

        for (Integer opcion : eliminar) {

            switch (opcion) {

                case 0 ->
                        vista.btnA.setDisable(true);

                case 1 ->
                        vista.btnB.setDisable(true);

                case 2 ->
                        vista.btnC.setDisable(true);

                case 3 ->
                        vista.btnD.setDisable(true);
            }
        }

        vista.btn5050.setText(
                "50/50 (" +
                        juego.getUsos5050Disponibles() +
                        ")"
        );

        if (!juego.puedeUsar5050()) {
            vista.btn5050.setDisable(true);
        }
    }

    private void usarTutor() {

        if (!juego.puedeUsarTutor()) {

            Alert alert =
                    new Alert(
                            Alert.AlertType.INFORMATION
                    );

            alert.setHeaderText(
                    "Tutor"
            );

            alert.setContentText(
                    "Ya utilizaste este comodín."
            );

            alert.show();

            return;
        }

        juego.consumirTutor();

        Alert pista =
                new Alert(
                        Alert.AlertType.INFORMATION
                );

        pista.setHeaderText(
                "Pista del Tutor"
        );

        pista.setContentText(
                juego.obtenerPistaActual()
        );

        pista.showAndWait();

        vista.btnTutor.setText(
                "Tutor (" +
                        juego.getUsosTutorDisponibles() +
                        ")"
        );

        if (!juego.puedeUsarTutor()) {
            vista.btnTutor.setDisable(true);
        }
    }

    private void usarSaltar() {

        if (!juego.puedeSaltar()) {

            Alert alert =
                    new Alert(
                            Alert.AlertType.INFORMATION
                    );

            alert.setContentText(
                    "No tienes más saltos disponibles."
            );

            alert.show();

            return;
        }

        Pregunta nueva =
                juego.saltarPregunta();

        juego.consumirSalto();

        vista.cargarPregunta(nueva);

        vista.btnSaltar.setText(
                "Saltar (" +
                        juego.getSaltosDisponibles() +
                        ")"
        );

        if (!juego.puedeSaltar()) {
            vista.btnSaltar.setDisable(true);
        }
    }

    private void iniciarTemporizador() {

        tiempoRestante =
                ConfiguracionJuego.TIEMPO_POR_PREGUNTA;

        vista.lblTiempo.setText(
                String.valueOf(tiempoRestante)
        );

        if (timeline != null) {
            timeline.stop();
        }

        timeline = new Timeline(
                new KeyFrame(
                        Duration.seconds(1),
                        e -> actualizarTiempo()
                )
        );

        timeline.setCycleCount(
                Timeline.INDEFINITE
        );

        timeline.play();
    }

    private void actualizarTiempo() {

        tiempoRestante--;

        vista.lblTiempo.setText(
                String.valueOf(tiempoRestante)
        );

        if (tiempoRestante <= 0) {

            timeline.stop();

            finalizarPorTiempo();
        }
    }

    private void finalizarPorTiempo() {

        Platform.runLater(() -> {

            Alert alert =
                    new Alert(
                            Alert.AlertType.INFORMATION
                    );

            alert.setHeaderText(
                    "Tiempo agotado"
            );

            alert.setContentText(
                    "La partida ha finalizado.\n\n"
                            + "Puntaje: "
                            + juego.getPuntaje()
                            + "\n"
                            + "Último punto seguro: "
                            + juego.getUltimoPuntoSeguro()
            );

            alert.showAndWait();

            deshabilitarJuego();
        });
    }

    private void deshabilitarJuego() {

        vista.btnA.setDisable(true);
        vista.btnB.setDisable(true);
        vista.btnC.setDisable(true);
        vista.btnD.setDisable(true);

        vista.btn5050.setDisable(true);
        vista.btnTutor.setDisable(true);
        vista.btnSaltar.setDisable(true);
    }
}