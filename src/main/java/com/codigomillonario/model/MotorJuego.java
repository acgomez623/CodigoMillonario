package com.codigomillonario.model;

import java.util.List;

/**
 * Controla y gestiona la máquina de estados y las reglas del juego.
 * * @author Alejandro Giraldo Guzman
 * @author Angie Carolina Gomez Garces
 * @author Fabian Camilo Guasca
 * @version 1.0
 */
public class MotorJuego {

	private List<Pregunta> preguntasPartida;
	private int nivelActual;
	private boolean comodin5050Usado;
	private boolean comodinTutorUsado;
	private boolean comodinSaltoUsado;

	/**
	 * Constructor para el motor de juego.
	 * * @param preguntas Lista de preguntas asignadas para la partida.
	 */
	public MotorJuego(List<Pregunta> preguntas) {
		this.preguntasPartida = preguntas;
		this.nivelActual = 1;
		this.comodin5050Usado = false;
		this.comodinTutorUsado = false;
		this.comodinSaltoUsado = false;
	}

	/**
	 * Registra la opción elegida por el jugador y avanza de nivel si es correcta.
	 * * @param indiceSeleccionado Índice numérico de la opción elegida.
	 * @return true si la respuesta es correcta, false de lo contrario.
	 */
	public boolean registrarRespuestaJugador(int indiceSeleccionado) {
		Pregunta preguntaActual = obtenerPreguntaActual();
		if (preguntaActual.verificarRespuesta(indiceSeleccionado)) {
			if (nivelActual < 15) {
				nivelActual++;
			}
			return true;
		}
		return false;
	}

	/**
	 * Calcula el puntaje económico garantizado de acuerdo al nivel actual.
	 * * @return int con el valor del puntaje asegurado.
	 */
	public int calcularPuntajeGarantizado() {
		if (nivelActual > 10) {
			return 100000;
		} else if (nivelActual > 5) {
			return 10000;
		}
		return 0;
	}

	/**
	 * Activa el uso del comodín 50:50.
	 * * @return true si se activó con éxito, false si ya se había usado.
	 */
	public boolean usarComodin5050() {
		if (!comodin5050Usado) {
			comodin5050Usado = true;
			return true;
		}
		return false;
	}

	/**
	 * Activa el uso del comodín del Tutor.
	 * * @return true si se activó con éxito, false si ya se había usado.
	 */
	public boolean usarComodinTutor() {
		if (!comodinTutorUsado) {
			comodinTutorUsado = true;
			return true;
		}
		return false;
	}

	/**
	 * Activa el uso del comodín de Salto.
	 * * @return true si se aplicó el salto con éxito, false si ya se había usado.
	 */
	public boolean usarComodinSalto() {
		if (!comodinSaltoUsado) {
			comodinSaltoUsado = true;
			if (nivelActual < 15) {
				nivelActual++;
			}
			return true;
		}
		return false;
	}

	/**
	 * Obtiene el objeto pregunta asignado al nivel de juego actual.
	 * * @return Objeto de tipo Pregunta.
	 */
	public Pregunta obtenerPreguntaActual() {
		return preguntasPartida.get(nivelActual - 1);
	}

	/**
	 * Obtiene el nivel actual en el que va la partida.
	 * * @return int indicando el nivel.
	 */
	public int getNivelActual() {
		return nivelActual;
	}

	/**
	 * Verifica si el comodín 50:50 ya fue consumido.
	 * * @return true si ya se usó, false de lo contrario.
	 */
	public boolean isComodin5050Usado() {
		return comodin5050Usado;
	}

	/**
	 * Verifica si el comodín del Tutor ya fue consumido.
	 * * @return true si ya se usó, false de lo contrario.
	 */
	public boolean isComodinTutorUsado() {
		return comodinTutorUsado;
	}

	/**
	 * Verifica si el comodín de Salto ya fue consumido.
	 * * @return true si ya se usó, false de lo contrario.
	 */
	public boolean isComodinSaltoUsado() {
		return comodinSaltoUsado;
	}
}