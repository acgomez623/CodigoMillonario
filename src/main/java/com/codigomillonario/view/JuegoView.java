package com.codigomillonario.view;

import com.codigomillonario.model.Pregunta;
import javafx.geometry.Insets;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.TextArea;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;

public class JuegoView extends BorderPane {

    public Label lblTiempo = new Label("60");
    public Label lblNivelActual = new Label("Pregunta 1");

    public Label lblPregunta = new Label();

    public TextArea txtCodigo = new TextArea();

    public Button btnA = new Button();
    public Button btnB = new Button();
    public Button btnC = new Button();
    public Button btnD = new Button();

    public Button btn5050 = new Button("50/50");
    public Button btnTutor = new Button("Tutor");
    public Button btnSaltar = new Button("Saltar");

    public ListView<String> niveles = new ListView<>();

    public Label lblPuntaje =
            new Label("Puntaje: 0");

    public JuegoView() {
        crearVista();
    }

    private void crearVista() {

        setPadding(new Insets(15));

        // PANEL SUPERIOR
        HBox superior = new HBox(
                20,
                lblNivelActual,
                lblPuntaje,
                new Label("Tiempo:"),
                lblTiempo
        );

        setTop(superior);

        // PREGUNTA Y CÓDIGO
        VBox centro = new VBox(15);

        txtCodigo.setEditable(false);
        txtCodigo.setPrefHeight(200);

        GridPane respuestas = new GridPane();

        respuestas.setHgap(10);
        respuestas.setVgap(10);

        btnA.setMaxWidth(Double.MAX_VALUE);
        btnB.setMaxWidth(Double.MAX_VALUE);
        btnC.setMaxWidth(Double.MAX_VALUE);
        btnD.setMaxWidth(Double.MAX_VALUE);

        respuestas.add(btnA, 0, 0);
        respuestas.add(btnB, 1, 0);
        respuestas.add(btnC, 0, 1);
        respuestas.add(btnD, 1, 1);

        centro.getChildren().addAll(
                lblPregunta,
                txtCodigo,
                respuestas
        );

        setCenter(centro);

        // ÁRBOL DE NIVELES
        niveles.setPrefWidth(200);

        setRight(niveles);

        // COMODINES
        HBox ayudas = new HBox(
                15,
                btn5050,
                btnTutor,
                btnSaltar
        );

        setBottom(ayudas);

        niveles.setMouseTransparent(true);
        niveles.setFocusTraversable(false);
    }

    public void cargarPregunta(Pregunta pregunta) {

        lblPregunta.setText(
                pregunta.getEnunciado()
        );

        txtCodigo.setText(
                pregunta.getCodigo()
        );

        btnA.setText(
                pregunta.getOpciones().get(0)
        );

        btnB.setText(
                pregunta.getOpciones().get(1)
        );

        btnC.setText(
                pregunta.getOpciones().get(2)
        );

        btnD.setText(
                pregunta.getOpciones().get(3)
        );

        // Rehabilita botones por si un comodín los deshabilitó
        btnA.setDisable(false);
        btnB.setDisable(false);
        btnC.setDisable(false);
        btnD.setDisable(false);
    }

    public void actualizarNivelActual(
            int preguntaActual,
            int totalPreguntas) {

        lblNivelActual.setText(
                "Pregunta "
                        + preguntaActual
                        + " de "
                        + totalPreguntas
        );
    }

    public void cargarNiveles() {

        niveles.getItems().clear();

        for (int i = 15; i >= 1; i--) {

            String texto = String.valueOf(i);

            if (i == 10 || i == 5) {
                texto += " ★";
            }

            niveles.getItems().add(texto);
        }
    }

    public void actualizarArbol(
            int preguntaActual,
            int totalPreguntas) {

        niveles.getSelectionModel()
                .select(
                        totalPreguntas
                                - preguntaActual
                );
    }

    public void actualizarPuntaje(
            int puntaje) {

        lblPuntaje.setText(
                "Puntaje: " + puntaje
        );
    }
}