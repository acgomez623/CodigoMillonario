package com.codigomillonario.controller;

import com.codigomillonario.model.ConfiguracionJuego;
import com.codigomillonario.model.Pregunta;
import com.codigomillonario.service.JuegoService;
import com.codigomillonario.view.JuegoView;
import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.application.Platform;
import javafx.scene.control.Alert;
import javafx.scene.control.ButtonBar;
import javafx.scene.control.ButtonType;
import javafx.util.Duration;

import java.util.List;

/**
 * Controlador de la pantalla de juego de Código Millonario.
 *
 * <p>Coordina la interacción entre {@link JuegoView} y {@link JuegoService}:
 * gestiona el temporizador por pregunta, delega la validación de respuestas
 * al servicio, actualiza la vista tras cada acción y controla el flujo
 * completo de la partida (respuesta correcta/incorrecta, fin por tiempo,
 * uso de comodines).</p>
 */
public class JuegoController {

    /** Vista del juego que este controlador gestiona. */
    private final JuegoView vista;

    /** Servicio de lógica de negocio de la partida. */
    private final JuegoService juego;

    /** Animación que hace decrementar el temporizador cada segundo. */
    private Timeline timeline;

    /** Segundos restantes para responder la pregunta actual. */
    private int tiempoRestante;

    /**
     * Crea el controlador, vincula la vista y el servicio, inicializa el juego
     * y actualiza los textos de los botones de comodín con los usos disponibles.
     *
     * @param vista  vista del juego a controlar
     * @param juego  servicio que contiene la lógica de negocio de la partida
     */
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

    /**
     * Inicializa la vista con los datos de la primera pregunta, carga el árbol de niveles,
     * arranca el temporizador y registra los manejadores de eventos.
     */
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

    /**
     * Enlaza cada botón de la vista con su manejador de evento correspondiente.
     */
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

    /**
     * Procesa la respuesta seleccionada por el jugador.
     *
     * <p>Si la respuesta es correcta, actualiza el puntaje y avanza a la siguiente
     * pregunta (o muestra el mensaje de victoria si era la última). Si es incorrecta,
     * detiene el temporizador, muestra el resultado y cierra la aplicación.</p>
     *
     * @param opcion índice base-0 de la opción seleccionada (0 = A, 1 = B, 2 = C, 3 = D)
     */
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

            timeline.stop();

            alert.setHeaderText(
                    "Fin del juego"
            );

            alert.setContentText(
                    "Respuesta incorrecta.\n\n"
                            + "Puntaje obtenido: "
                            + juego.getPuntaje()
                            + "\n\n"
                            + "Último punto seguro: "
                            + juego.getUltimoPuntoSeguro()
            );

            alert.getButtonTypes().setAll(
                    new ButtonType("Salir", ButtonBar.ButtonData.OK_DONE)
            );

            alert.showAndWait();

            Platform.exit();
        }
    }

    /**
     * Aplica el comodín 50/50: deshabilita dos botones de respuesta incorrecta
     * y actualiza el contador de usos restantes en el botón.
     *
     * <p>Si el jugador ya agotó este comodín, muestra un aviso y no realiza ninguna acción.</p>
     */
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

    /**
     * Aplica el comodín Tutor: muestra en un diálogo la pista de la pregunta actual
     * y actualiza el contador de usos restantes en el botón.
     *
     * <p>Si el jugador ya agotó este comodín, muestra un aviso y no realiza ninguna acción.</p>
     */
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

    /**
     * Aplica el comodín Saltar: reemplaza la pregunta actual por una nueva del mismo
     * nivel, actualiza la vista y el contador de saltos restantes en el botón.
     *
     * <p>Si el jugador ya agotó los saltos, muestra un aviso y no realiza ninguna acción.</p>
     */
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

    /**
     * Reinicia y arranca el temporizador para la pregunta actual.
     *
     * <p>Detiene cualquier {@link Timeline} previa, restablece {@link #tiempoRestante}
     * al valor configurado en {@link ConfiguracionJuego#TIEMPO_POR_PREGUNTA} y elimina
     * el estilo de urgencia de la etiqueta de tiempo si estaba activo.</p>
     */
    private void iniciarTemporizador() {

        tiempoRestante =
                ConfiguracionJuego.TIEMPO_POR_PREGUNTA;

        vista.lblTiempo.setText(
                String.valueOf(tiempoRestante)
        );

        vista.lblTiempo.getStyleClass()
                .remove("juego-chip-tiempo-urgente");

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

    /**
     * Decrementa el contador de tiempo en un segundo, actualiza la etiqueta en la vista
     * y aplica el estilo de urgencia cuando quedan 10 segundos o menos.
     *
     * <p>Cuando el tiempo llega a cero, detiene el {@link Timeline} y llama a
     * {@link #finalizarPorTiempo()}.</p>
     */
    private void actualizarTiempo() {

        tiempoRestante--;

        vista.lblTiempo.setText(
                String.valueOf(tiempoRestante)
        );

        if (tiempoRestante <= 10
                && !vista.lblTiempo.getStyleClass()
                        .contains("juego-chip-tiempo-urgente")) {

            vista.lblTiempo.getStyleClass()
                    .add("juego-chip-tiempo-urgente");
        }

        if (tiempoRestante <= 0) {

            timeline.stop();

            finalizarPorTiempo();
        }
    }

    /**
     * Muestra el diálogo de fin de partida por tiempo agotado (en el hilo de JavaFX)
     * con el puntaje obtenido y el último punto seguro, y luego deshabilita todos
     * los controles de juego.
     */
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

    /**
     * Deshabilita todos los botones de respuesta y de comodín para impedir
     * interacciones una vez finalizada la partida.
     */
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
