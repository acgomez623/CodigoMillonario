package com.codigomillonario;

/**
 * Clase principal de inicio para el sistema del juego Codigo Millonario.
 * Actúa como el punto de entrada para la ejecución de la aplicación.
 * * @author Alejandro Giraldo Guzman
 * @author Angie Carolina Gomez Garces
 * @author Fabian Camilo Guasca
 * @version 1.0
 */
public class Main {

    /**
     * Constructor por defecto explícito requerido por el estándar Javadoc.
     */
    public Main() {
        // Constructor requerido para documentación formal
    }

    /**
     * Método principal de arranque del flujo de la aplicación.
     * * @param args Argumentos de la línea de comandos pasados al iniciar.
     */
    public static void main(String[] args) {
        System.out.printf("Hello and welcome!");

        for (int i = 1; i <= 5; i++) {
            System.out.println("i = " + i);
        }
    }
}