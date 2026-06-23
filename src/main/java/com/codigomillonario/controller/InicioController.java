package com.codigomillonario.controller;

import com.codigomillonario.view.InicioView;
import javafx.scene.control.Alert;
import javafx.stage.Stage;

/**
 * Controlador de la pantalla de inicio de Código Millonario.
 *
 * <p>Gestiona los eventos de los botones de {@link InicioView}:
 * iniciar la partida, mostrar las instrucciones y cerrar la aplicación.
 * Sigue el patrón MVC desacoplando la vista de la lógica de navegación.</p>
 */
public class InicioController {

    /** Vista de inicio a la que este controlador está asociado. */
    private final InicioView vista;

    /** Referencia al escenario principal, usada para cerrar la aplicación. */
    private final Stage stage;

    /** Acción que se ejecuta cuando el jugador pulsa el botón Jugar. */
    private Runnable accionJugar;

    /**
     * Crea el controlador, almacena las referencias y registra los manejadores de eventos.
     *
     * @param vista referencia a la {@link InicioView} que se va a controlar
     * @param stage escenario principal de la aplicación
     */
    public InicioController(InicioView vista, Stage stage) {
        this.vista = vista;
        this.stage = stage;
        configurarEventos();
    }

    /**
     * Registra la acción que se ejecutará cuando el usuario pulse el botón Jugar.
     *
     * <p>Se utiliza para inyectar desde {@link com.codigomillonario.Main} la lógica
     * de transición hacia la pantalla de juego, manteniendo el controlador
     * desacoplado de esa dependencia.</p>
     *
     * @param accion {@link Runnable} que inicia la transición al juego
     */
    public void alJugar(Runnable accion) {
        this.accionJugar = accion;
    }

    /**
     * Enlaza los manejadores de eventos a cada botón de la vista de inicio.
     */
    private void configurarEventos() {

        vista.btnJugar.setOnAction(e -> {
            if (accionJugar != null) accionJugar.run();
        });

        vista.btnInstrucciones.setOnAction(e -> mostrarInstrucciones());

        vista.btnSalir.setOnAction(e -> stage.close());
    }

    /**
     * Muestra un diálogo informativo con las instrucciones completas del juego,
     * incluyendo objetivo, niveles, tiempo, comodines y puntos de seguridad.
     */
    private void mostrarInstrucciones() {

        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Instrucciones");
        alert.setHeaderText("Como jugar Codigo Millonario");
        alert.setContentText(
            "OBJETIVO\n" +
            "Responde 15 preguntas sobre Java y alcanza el puntaje maximo.\n\n" +
            "NIVELES\n" +
            "  Preguntas  1 -  5:  Basico\n" +
            "  Preguntas  6 - 10:  Intermedio\n" +
            "  Preguntas 11 - 15:  Avanzado\n\n" +
            "TIEMPO\n" +
            "  Tienes 60 segundos por pregunta.\n\n" +
            "COMODINES\n" +
            "  50/50  — Elimina 2 respuestas incorrectas\n" +
            "  Tutor  — Muestra una pista\n" +
            "  Saltar — Cambia la pregunta (3 veces)\n\n" +
            "PUNTOS SEGUROS\n" +
            "  Las preguntas 5 y 10 son puntos de seguridad.\n" +
            "  Si fallas conservas el puntaje del ultimo punto seguro."
        );
        alert.showAndWait();
    }
}
