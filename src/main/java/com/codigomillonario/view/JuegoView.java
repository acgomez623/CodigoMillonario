package com.codigomillonario.view;

import com.codigomillonario.model.Pregunta;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.TextArea;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.ColumnConstraints;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;

/**
 * Vista principal de la pantalla de juego de Código Millonario.
 *
 * <p>Extiende {@link BorderPane} y organiza la interfaz en cuatro zonas:
 * <ul>
 *   <li><b>Top:</b> barra con el número de pregunta, puntaje y temporizador.</li>
 *   <li><b>Center:</b> enunciado, fragmento de código y cuatro botones de respuesta.</li>
 *   <li><b>Right:</b> panel lateral con el árbol de niveles.</li>
 *   <li><b>Bottom:</b> barra de comodines (50/50, Tutor, Saltar).</li>
 * </ul>
 * </p>
 *
 * <p>Los componentes públicos son gestionados por
 * {@link com.codigomillonario.controller.JuegoController}.</p>
 */
public class JuegoView extends BorderPane {

    /** Etiqueta que muestra el número de pregunta actual sobre el total (ej. "Pregunta 3 de 15"). */
    public Label lblNivelActual = new Label("Pregunta 1 de 15");

    /** Etiqueta que muestra el puntaje acumulado del jugador. */
    public Label lblPuntaje     = new Label("Puntaje: 0");

    /** Etiqueta que muestra los segundos restantes para responder la pregunta actual. */
    public Label lblTiempo      = new Label("60");

    /** Etiqueta que muestra el texto del enunciado de la pregunta. */
    public Label    lblPregunta = new Label();

    /** Área de texto de solo lectura que muestra el fragmento de código de la pregunta. */
    public TextArea txtCodigo   = new TextArea();

    /** Botón de la opción A. */
    public Button btnA = new Button();

    /** Botón de la opción B. */
    public Button btnB = new Button();

    /** Botón de la opción C. */
    public Button btnC = new Button();

    /** Botón de la opción D. */
    public Button btnD = new Button();

    /** Botón del comodín 50/50 (elimina dos respuestas incorrectas). */
    public Button btn5050  = new Button("50/50");

    /** Botón del comodín Tutor (muestra la pista de la pregunta). */
    public Button btnTutor = new Button("Tutor");

    /** Botón del comodín Saltar (reemplaza la pregunta actual por otra del mismo nivel). */
    public Button btnSaltar = new Button("Saltar");

    /** Lista lateral que muestra los 15 niveles/preguntas con indicador de puntos seguros. */
    public ListView<String> niveles = new ListView<>();

    /**
     * Crea la vista del juego y ensambla todos sus componentes gráficos.
     */
    public JuegoView() {
        construir();
    }

    /**
     * Coordina la construcción de las cuatro zonas del {@link BorderPane}.
     */
    private void construir() {
        getStyleClass().add("juego-root");

        construirBarraTop();
        construirCentro();
        construirPanelLateral();
        construirBarraComodines();
    }

    /**
     * Construye la barra superior con el indicador de pregunta, el puntaje y el temporizador.
     */
    private void construirBarraTop() {

        lblNivelActual.getStyleClass().add("juego-chip-pregunta");
        lblPuntaje.getStyleClass().add("juego-chip-puntaje");
        lblTiempo.getStyleClass().add("juego-chip-tiempo");

        Label iconoTiempo = new Label("⏱");
        iconoTiempo.getStyleClass().add("juego-label-tiempo-icono");

        Region spacer1 = new Region();
        HBox.setHgrow(spacer1, Priority.ALWAYS);
        Region spacer2 = new Region();
        HBox.setHgrow(spacer2, Priority.ALWAYS);

        HBox barra = new HBox(10,
                lblNivelActual, spacer1,
                lblPuntaje,     spacer2,
                iconoTiempo,    lblTiempo
        );
        barra.setAlignment(Pos.CENTER_LEFT);
        barra.getStyleClass().add("juego-barra-top");

        setTop(barra);
    }

    /**
     * Construye la zona central con el enunciado, el área de código y
     * la cuadrícula 2×2 de botones de respuesta.
     */
    private void construirCentro() {

        lblPregunta.getStyleClass().add("juego-enunciado");
        lblPregunta.setWrapText(true);

        txtCodigo.setEditable(false);
        txtCodigo.setPrefHeight(175);
        txtCodigo.getStyleClass().add("juego-codigo");

        ColumnConstraints col = new ColumnConstraints();
        col.setPercentWidth(50);
        col.setHgrow(Priority.ALWAYS);
        col.setFillWidth(true);

        ColumnConstraints col2 = new ColumnConstraints();
        col2.setPercentWidth(50);
        col2.setHgrow(Priority.ALWAYS);
        col2.setFillWidth(true);

        GridPane respuestas = new GridPane();
        respuestas.setHgap(10);
        respuestas.setVgap(10);
        respuestas.setMaxWidth(Double.MAX_VALUE);
        respuestas.getColumnConstraints().addAll(col, col2);

        for (Button btn : new Button[]{btnA, btnB, btnC, btnD}) {
            btn.setMaxWidth(Double.MAX_VALUE);
            btn.getStyleClass().add("btn-respuesta");
        }

        respuestas.add(btnA, 0, 0);
        respuestas.add(btnB, 1, 0);
        respuestas.add(btnC, 0, 1);
        respuestas.add(btnD, 1, 1);

        VBox centro = new VBox(12, lblPregunta, txtCodigo, respuestas);
        centro.getStyleClass().add("juego-centro");

        setCenter(centro);
    }

    /**
     * Construye el panel lateral derecho que contiene la lista de niveles/preguntas.
     */
    private void construirPanelLateral() {

        Label tituloPanel = new Label("N I V E L E S");
        tituloPanel.getStyleClass().add("juego-titulo-panel");
        tituloPanel.setMaxWidth(Double.MAX_VALUE);
        tituloPanel.setAlignment(Pos.CENTER);

        niveles.setPrefWidth(155);
        niveles.getStyleClass().add("lista-niveles");
        niveles.setMouseTransparent(true);
        niveles.setFocusTraversable(false);

        VBox panel = new VBox(0, tituloPanel, niveles);
        panel.getStyleClass().add("juego-panel-lateral");
        VBox.setVgrow(niveles, Priority.ALWAYS);

        setRight(panel);
    }

    /**
     * Construye la barra inferior con los tres botones de comodín.
     */
    private void construirBarraComodines() {

        for (Button btn : new Button[]{btn5050, btnTutor, btnSaltar}) {
            btn.getStyleClass().add("btn-comodin");
        }

        HBox barra = new HBox(14, btn5050, btnTutor, btnSaltar);
        barra.setAlignment(Pos.CENTER);
        barra.getStyleClass().add("juego-barra-comodines");

        setBottom(barra);
    }

    /**
     * Carga el contenido de una pregunta en la vista: enunciado, código y opciones de respuesta.
     *
     * <p>Además habilita todos los botones de respuesta en caso de que alguno hubiera
     * sido deshabilitado por el comodín 50/50.</p>
     *
     * @param pregunta la pregunta cuyos datos se mostrarán en pantalla
     */
    public void cargarPregunta(Pregunta pregunta) {

        lblPregunta.setText(pregunta.getEnunciado());
        txtCodigo.setText(pregunta.getCodigo());

        btnA.setText(pregunta.getOpciones().get(0));
        btnB.setText(pregunta.getOpciones().get(1));
        btnC.setText(pregunta.getOpciones().get(2));
        btnD.setText(pregunta.getOpciones().get(3));

        btnA.setDisable(false);
        btnB.setDisable(false);
        btnC.setDisable(false);
        btnD.setDisable(false);
    }

    /**
     * Actualiza la etiqueta superior con el número de pregunta actual y el total.
     *
     * @param preguntaActual número base-1 de la pregunta en curso
     * @param totalPreguntas total de preguntas de la partida
     */
    public void actualizarNivelActual(int preguntaActual, int totalPreguntas) {
        lblNivelActual.setText(
                "Pregunta " + preguntaActual + " de " + totalPreguntas
        );
    }

    /**
     * Rellena la lista lateral con los números de pregunta del 15 al 1,
     * marcando los puntos de seguridad 5 y 10 con el símbolo ★.
     */
    public void cargarNiveles() {

        niveles.getItems().clear();

        for (int i = 15; i >= 1; i--) {
            String texto = String.valueOf(i);
            if (i == 10 || i == 5) texto += " ★";
            niveles.getItems().add(texto);
        }
    }

    /**
     * Resalta en la lista lateral la fila correspondiente a la pregunta actual.
     *
     * @param preguntaActual número base-1 de la pregunta en curso
     * @param totalPreguntas total de preguntas de la partida
     */
    public void actualizarArbol(int preguntaActual, int totalPreguntas) {
        niveles.getSelectionModel().select(totalPreguntas - preguntaActual);
    }

    /**
     * Actualiza la etiqueta de puntaje con el valor recibido.
     *
     * @param puntaje puntaje acumulado que se mostrará
     */
    public void actualizarPuntaje(int puntaje) {
        lblPuntaje.setText("Puntaje: " + puntaje);
    }
}
