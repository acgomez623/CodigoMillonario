package com.codigomillonario;

import com.codigomillonario.controller.InicioController;
import com.codigomillonario.controller.JuegoController;
import com.codigomillonario.service.JuegoService;
import com.codigomillonario.view.InicioView;
import com.codigomillonario.view.JuegoView;
import javafx.animation.FadeTransition;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;
import javafx.util.Duration;

/**
 * Punto de entrada de la aplicación Código Millonario.
 *
 * <p>Extiende {@link Application} de JavaFX y gestiona la navegación entre
 * la pantalla de inicio ({@link InicioView}) y la pantalla de juego ({@link JuegoView}),
 * aplicando una transición de desvanecimiento entre ambas.</p>
 */
public class Main extends Application {

    /**
     * Inicializa y muestra la ventana principal de la aplicación.
     *
     * @param stage el escenario primario proporcionado por JavaFX
     */
    @Override
    public void start(Stage stage) {
        mostrarInicio(stage);
    }

    /**
     * Construye y configura la pantalla de inicio dentro del escenario dado.
     *
     * <p>Crea la {@link InicioView}, le asigna la hoja de estilos CSS,
     * instancia el {@link InicioController} y registra la acción que
     * dispara la transición al juego.</p>
     *
     * @param stage el escenario en el que se mostrará la pantalla de inicio
     */
    private void mostrarInicio(Stage stage) {

        InicioView inicioView = new InicioView();

        Scene scene = new Scene(inicioView, 1200, 700);
        scene.getStylesheets().add(
                getClass().getResource("/styles/estilos.css").toExternalForm()
        );

        InicioController inicioController = new InicioController(inicioView, stage);
        inicioController.alJugar(() -> iniciarJuego(stage, scene));

        stage.setTitle("Codigo Millonario");
        stage.setScene(scene);
        stage.setResizable(false);
        stage.show();
    }

    /**
     * Realiza la transición animada desde la pantalla de inicio hacia la pantalla de juego.
     *
     * <p>Ejecuta un {@link FadeTransition} de salida sobre la raíz actual de la escena;
     * al terminar, reemplaza la raíz por una nueva {@link JuegoView}, instancia los
     * componentes del juego ({@link JuegoService}, {@link JuegoController}) y ejecuta
     * un {@link FadeTransition} de entrada.</p>
     *
     * @param stage el escenario principal de la aplicación
     * @param scene la escena cuya raíz será reemplazada
     */
    private void iniciarJuego(Stage stage, Scene scene) {

        FadeTransition fadeOut = new FadeTransition(
                Duration.millis(300),
                scene.getRoot()
        );
        fadeOut.setFromValue(1);
        fadeOut.setToValue(0);

        fadeOut.setOnFinished(e -> {

            JuegoView juegoView = new JuegoView();
            JuegoService juegoService = new JuegoService();
            new JuegoController(juegoView, juegoService);

            scene.setRoot(juegoView);

            FadeTransition fadeIn = new FadeTransition(
                    Duration.millis(450),
                    juegoView
            );
            fadeIn.setFromValue(0);
            fadeIn.setToValue(1);
            fadeIn.play();
        });

        fadeOut.play();
    }

    /**
     * Método principal que lanza la aplicación JavaFX.
     *
     * @param args argumentos de línea de comandos (no utilizados)
     */
    public static void main(String[] args) {
        launch();
    }
}
