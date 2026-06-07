package com.codigomillonario;

import com.codigomillonario.controller.JuegoController;
import com.codigomillonario.service.JuegoService;
import com.codigomillonario.view.JuegoView;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.stage.Stage;

public class Main extends Application {

    @Override
    public void start(Stage stage) {

        JuegoView vista =
                new JuegoView();

        JuegoService juego =
                new JuegoService();

        new JuegoController(
                vista,
                juego
        );

        Scene scene =
                new Scene(
                        vista,
                        1200,
                        700
                );

        stage.setTitle(
                "Código Millonario"
        );

        stage.setScene(scene);

        stage.show();
    }

    private void responder(
            int opcion,
            JuegoService juego,
            JuegoView vista) {

        boolean correcta =
                juego.validarRespuesta(opcion);

        Alert alert =
                new Alert(
                        Alert.AlertType.INFORMATION
                );

        if (correcta) {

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

            } else {

                Alert fin =
                        new Alert(
                                Alert.AlertType.INFORMATION
                        );

                fin.setContentText(
                        "¡Has completado la partida!"
                );

                fin.showAndWait();
            }

        } else {

            alert.setContentText(
                    "Respuesta incorrecta"
            );

            alert.showAndWait();
        }
    }

    public static void main(String[] args) {
        launch();
    }
}