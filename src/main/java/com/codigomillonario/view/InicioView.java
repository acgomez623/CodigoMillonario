package com.codigomillonario.view;

import javafx.animation.Animation;
import javafx.animation.FadeTransition;
import javafx.animation.ScaleTransition;
import javafx.animation.TranslateTransition;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Pane;
import javafx.scene.layout.Region;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.util.Duration;

/**
 * Vista de la pantalla de inicio de Código Millonario.
 *
 * <p>Extiende {@link StackPane} y construye la interfaz de bienvenida con:
 * logotipo, título, estadísticas de partida, botones de acción y un fondo
 * animado con círculos flotantes y fragmentos de código decorativos.</p>
 *
 * <p>Los botones públicos son enlazados por {@link com.codigomillonario.controller.InicioController}
 * para gestionar los eventos de interacción del usuario.</p>
 */
public class InicioView extends StackPane {

    /** Botón para iniciar una nueva partida. */
    public Button btnJugar        = new Button("¡ JUGAR ! ");

    /** Botón para mostrar el diálogo de instrucciones del juego. */
    public Button btnInstrucciones = new Button("Instrucciones");

    /** Botón para cerrar la aplicación. */
    public Button btnSalir         = new Button("Salir");

    /**
     * Crea la vista de inicio, construye todos sus componentes y lanza las animaciones.
     */
    public InicioView() {
        construir();
        animar();
    }

    /**
     * Ensambla todos los nodos de la pantalla de inicio:
     * fondo decorativo, logo, título, estadísticas y botones.
     */
    private void construir() {
        getStyleClass().add("inicio-root");
        setPrefSize(1200, 700);

        Pane fondo = crearFondo();

        VBox contenido = new VBox(22);
        contenido.setAlignment(Pos.CENTER);
        contenido.setMaxWidth(760);
        contenido.setPadding(new Insets(30, 40, 30, 40));

        Label logo = new Label("💰");
        logo.getStyleClass().add("inicio-logo");

        Label titulo = new Label("CÓDIGO MILLONARIO");
        titulo.getStyleClass().add("inicio-titulo");

        Label subtitulo = new Label("¿Eres el mejor programador de Java?");
        subtitulo.getStyleClass().add("inicio-subtitulo");

        HBox stats = crearStats();

        Region espacio = new Region();
        espacio.setPrefHeight(10);

        btnJugar.getStyleClass().add("btn-jugar");
        btnInstrucciones.getStyleClass().add("btn-secundario");
        btnSalir.getStyleClass().add("btn-peligro");

        VBox botones = new VBox(12, btnJugar, btnInstrucciones, btnSalir);
        botones.setAlignment(Pos.CENTER);

        Label version = new Label("v1.0  •  Java Edition");
        version.getStyleClass().add("inicio-version");

        contenido.getChildren().addAll(
                logo, titulo, subtitulo,
                stats, espacio,
                botones, version
        );

        getChildren().addAll(fondo, contenido);
    }

    /**
     * Crea la barra horizontal de estadísticas que resume las reglas de la partida
     * (preguntas, comodines, tiempo por pregunta y puntos máximos).
     *
     * @return contenedor {@link HBox} con las cuatro tarjetas de estadísticas
     */
    private HBox crearStats() {
        HBox hbox = new HBox(18);
        hbox.setAlignment(Pos.CENTER);
        hbox.getChildren().addAll(
                crearCard("15",   "Preguntas"),
                crearCard("3",    "Comodines"),
                crearCard("60s",  "Por pregunta"),
                crearCard("1500", "Puntos máx.")
        );
        return hbox;
    }

    /**
     * Crea una tarjeta informativa con un valor numérico destacado y su descripción.
     *
     * @param valor       texto principal de la tarjeta (ej. "15", "60s")
     * @param descripcion etiqueta descriptiva del valor (ej. "Preguntas")
     * @return contenedor {@link VBox} con los dos labels de la tarjeta
     */
    private VBox crearCard(String valor, String descripcion) {
        VBox card = new VBox(4);
        card.setAlignment(Pos.CENTER);
        card.getStyleClass().add("deco-box");
        card.setMinWidth(115);

        Label lblValor = new Label(valor);
        lblValor.getStyleClass().add("deco-stat-label");

        Label lblDesc = new Label(descripcion);
        lblDesc.getStyleClass().add("deco-stat-desc");

        card.getChildren().addAll(lblValor, lblDesc);
        return card;
    }

    /**
     * Crea el panel de fondo decorativo con círculos de colores animados y
     * fragmentos de código Java semitransparentes distribuidos por la pantalla.
     *
     * @return panel {@link Pane} transparente a eventos de ratón con los elementos decorativos
     */
    private Pane crearFondo() {
        Pane pane = new Pane();
        pane.setMouseTransparent(true);
        pane.setPrefSize(1200, 700);

        double[][] circulos = {
            {120,  140, 280, 0.07},
            {1080, 110, 220, 0.09},
            {960,  580, 260, 0.06},
            {160,  530, 180, 0.06},
            {600,   60, 160, 0.08},
            {720,  660, 200, 0.05}
        };
        Color[] colores = {
            Color.web("#00D4FF"),
            Color.web("#7B2FBE"),
            Color.web("#00D4FF"),
            Color.web("#FFD700"),
            Color.web("#7B2FBE"),
            Color.web("#00FF88")
        };

        for (int i = 0; i < circulos.length; i++) {
            Circle c = new Circle(circulos[i][2] / 2);
            c.setLayoutX(circulos[i][0]);
            c.setLayoutY(circulos[i][1]);
            c.setFill(Color.color(
                    colores[i].getRed(),
                    colores[i].getGreen(),
                    colores[i].getBlue(),
                    circulos[i][3]));
            pane.getChildren().add(c);

            TranslateTransition tt = new TranslateTransition(
                    Duration.seconds(3.5 + i * 0.7), c);
            tt.setFromY(0);
            tt.setToY(-20 + i * 4);
            tt.setAutoReverse(true);
            tt.setCycleCount(Animation.INDEFINITE);
            tt.play();
        }

        String[] fragmentos = {
            "{ }", "//", "class", "int[]",
            "for", "return", "if (x > 0)", "Java",
            "0xFF", ">=", "System.out"
        };
        double[][] posTexto = {
            {55,  210}, {170, 460}, {1050, 270}, {940, 510},
            {85,  610}, {695, 75},  {490, 645},  {300, 110},
            {810, 210}, {1090, 510}, {410, 390}
        };

        for (int i = 0; i < fragmentos.length; i++) {
            Label lbl = new Label(fragmentos[i]);
            lbl.setLayoutX(posTexto[i][0]);
            lbl.setLayoutY(posTexto[i][1]);
            lbl.setStyle(
                "-fx-font-family: 'Consolas', monospace;" +
                "-fx-font-size: 13px;" +
                "-fx-text-fill: #00D4FF18;"
            );
            lbl.setMouseTransparent(true);
            pane.getChildren().add(lbl);
        }

        return pane;
    }

    /**
     * Inicia las animaciones de entrada de la pantalla:
     * un {@link FadeTransition} que hace aparecer gradualmente la vista y
     * un {@link ScaleTransition} de pulso continuo sobre el botón Jugar.
     */
    private void animar() {
        FadeTransition fadeIn = new FadeTransition(Duration.millis(750), this);
        fadeIn.setFromValue(0);
        fadeIn.setToValue(1);
        fadeIn.play();

        ScaleTransition pulso = new ScaleTransition(Duration.seconds(1.5), btnJugar);
        pulso.setFromX(1.0);
        pulso.setToX(1.035);
        pulso.setFromY(1.0);
        pulso.setToY(1.035);
        pulso.setAutoReverse(true);
        pulso.setCycleCount(Animation.INDEFINITE);
        pulso.play();
    }
}
