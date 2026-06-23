package com.codigomillonario.service;

import com.codigomillonario.model.ConfiguracionJuego;
import com.codigomillonario.model.Nivel;
import com.codigomillonario.model.Pregunta;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;

/**
 * Servicio central que contiene la lógica de negocio del juego Código Millonario.
 *
 * <p>Gestiona el flujo de la partida: selección aleatoria de preguntas por nivel,
 * validación de respuestas, cómputo del puntaje, puntos de seguridad y el
 * consumo de los tres comodines (50/50, Tutor y Saltar).</p>
 *
 * <p>Al instanciarse, usa {@link PreguntaLoader} para cargar el banco completo
 * de preguntas y genera automáticamente la secuencia de la partida.</p>
 */
public class JuegoService {

    /** Banco completo de preguntas cargado desde el JSON. */
    private final List<Pregunta> bancoPreguntas;

    /** Secuencia de preguntas seleccionadas para la partida actual. */
    private final List<Pregunta> preguntasPartida;

    /** Índice base-0 de la pregunta que se está respondiendo en este momento. */
    private int indiceActual;

    /** Usos restantes del comodín 50/50. */
    private int usos5050Disponibles =
            ConfiguracionJuego.COMODINES_5050;

    /** Usos restantes del comodín Tutor. */
    private int usosTutorDisponibles =
            ConfiguracionJuego.COMODINES_TUTOR;

    /** Saltos restantes que el jugador puede usar para cambiar una pregunta. */
    private int saltosDisponibles =
            ConfiguracionJuego.SALTOS_DISPONIBLES;

    /** Puntaje acumulado del jugador durante la partida. */
    private int puntaje = 0;

    /**
     * Número de la última pregunta de punto seguro superada (5 o 10).
     * Vale 0 si todavía no se ha alcanzado ningún punto seguro.
     */
    private int ultimoPuntoSeguro = 0;

    /**
     * Crea una nueva instancia del servicio, carga el banco de preguntas
     * y genera la secuencia aleatoria de la partida.
     */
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

    /**
     * Genera la secuencia de preguntas de la partida seleccionando aleatoriamente
     * el número configurado de preguntas de cada nivel.
     *
     * @param banco lista completa de preguntas disponibles
     * @return lista ordenada: primero básicas, luego intermedias, luego avanzadas
     */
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

    /**
     * Filtra las preguntas del banco por nivel, las mezcla y agrega la cantidad
     * solicitada a la lista de resultado.
     *
     * <p>Si el banco no tiene suficientes preguntas del nivel indicado,
     * se agregan todas las disponibles sin lanzar excepción.</p>
     *
     * @param banco     banco completo de preguntas
     * @param resultado lista a la que se agregarán las preguntas seleccionadas
     * @param nivel     nivel de dificultad a filtrar
     * @param cantidad  número máximo de preguntas a seleccionar
     */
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

    /**
     * Retorna la pregunta que el jugador debe responder en este momento.
     *
     * @return pregunta actual de la partida
     */
    public Pregunta obtenerPreguntaActual() {

        return preguntasPartida.get(
                indiceActual
        );
    }

    /**
     * Valida la opción seleccionada por el jugador y actualiza el puntaje si es correcta.
     *
     * <p>Si la respuesta es correcta también se evalúa si se alcanzó un punto de seguridad.</p>
     *
     * @param opcion índice base-0 de la opción seleccionada (0–3)
     * @return {@code true} si la opción coincide con la respuesta correcta, {@code false} en caso contrario
     */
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

    /**
     * Avanza al índice de la siguiente pregunta si quedan preguntas en la partida.
     *
     * @return {@code true} si se avanzó correctamente, {@code false} si ya se respondió
     *         la última pregunta
     */
    public boolean siguientePregunta() {

        if (indiceActual <
                preguntasPartida.size() - 1) {

            indiceActual++;

            return true;
        }

        return false;
    }

    /**
     * Retorna el índice base-0 de la pregunta actual.
     *
     * @return índice de la pregunta actual
     */
    public int getIndiceActual() {
        return indiceActual;
    }

    /**
     * Retorna el total de preguntas que conforman la partida.
     *
     * @return número total de preguntas de la partida
     */
    public int getTotalPreguntas() {
        return preguntasPartida.size();
    }

    /**
     * Indica si el jugador todavía puede usar el comodín 50/50.
     *
     * @return {@code true} si quedan usos disponibles
     */
    public boolean puedeUsar5050() {
        return usos5050Disponibles > 0;
    }

    /**
     * Decrementa en uno el contador de usos del comodín 50/50.
     */
    public void consumir5050() {
        usos5050Disponibles--;
    }

    /**
     * Retorna el número de usos restantes del comodín 50/50.
     *
     * @return usos disponibles del comodín 50/50
     */
    public int getUsos5050Disponibles() {
        return usos5050Disponibles;
    }

    /**
     * Determina qué dos opciones incorrectas deben ocultarse al aplicar el comodín 50/50.
     *
     * <p>Selecciona aleatoriamente dos de las tres opciones incorrectas de la pregunta actual.</p>
     *
     * @return lista con los índices base-0 de las dos opciones a deshabilitar
     */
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

    /**
     * Indica si el jugador todavía puede usar el comodín Tutor.
     *
     * @return {@code true} si quedan usos disponibles
     */
    public boolean puedeUsarTutor() {
        return usosTutorDisponibles > 0;
    }

    /**
     * Decrementa en uno el contador de usos del comodín Tutor.
     */
    public void consumirTutor() {
        usosTutorDisponibles--;
    }

    /**
     * Retorna el número de usos restantes del comodín Tutor.
     *
     * @return usos disponibles del comodín Tutor
     */
    public int getUsosTutorDisponibles() {
        return usosTutorDisponibles;
    }

    /**
     * Retorna la pista de la pregunta actual para ser mostrada por el comodín Tutor.
     *
     * @return texto de la pista de la pregunta actual
     */
    public String obtenerPistaActual() {

        return obtenerPreguntaActual()
                .getPista();
    }

    /**
     * Indica si el jugador todavía puede saltar la pregunta actual.
     *
     * @return {@code true} si quedan saltos disponibles
     */
    public boolean puedeSaltar() {
        return saltosDisponibles > 0;
    }

    /**
     * Decrementa en uno el contador de saltos disponibles.
     */
    public void consumirSalto() {
        saltosDisponibles--;
    }

    /**
     * Retorna el número de saltos restantes.
     *
     * @return saltos disponibles
     */
    public int getSaltosDisponibles() {
        return saltosDisponibles;
    }

    /**
     * Reemplaza la pregunta actual por una pregunta aleatoria del mismo nivel
     * que no haya sido utilizada en la partida.
     *
     * <p>Si no existe ninguna pregunta candidata (el banco está agotado para ese nivel),
     * se mantiene la pregunta actual sin cambios.</p>
     *
     * @return la nueva pregunta asignada, o la pregunta actual si no hay candidatas
     */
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

    /**
     * Retorna el puntaje acumulado del jugador en la partida actual.
     *
     * @return puntaje total obtenido hasta el momento
     */
    public int getPuntaje() {
        return puntaje;
    }

    /**
     * Retorna el número de la última pregunta de punto seguro superada.
     *
     * @return 5, 10 o 0 si aún no se ha alcanzado ningún punto seguro
     */
    public int getUltimoPuntoSeguro() {
        return ultimoPuntoSeguro;
    }

    /**
     * Actualiza {@link #ultimoPuntoSeguro} si la pregunta recién respondida
     * corresponde a un punto de seguridad definido en {@link ConfiguracionJuego}.
     */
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
