package com.codigomillonario.service;

import com.codigomillonario.model.Pregunta;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.InputStream;
import java.util.List;

/**
 * Carga el banco de preguntas desde el archivo JSON de recursos.
 *
 * <p>Lee el archivo {@code questions/preguntas.json} del classpath y lo
 * deserializa en una lista de objetos {@link Pregunta} usando Jackson.</p>
 */
public class PreguntaLoader {

    /**
     * Lee y deserializa todas las preguntas del archivo {@code questions/preguntas.json}.
     *
     * @return lista con todas las preguntas del banco
     * @throws RuntimeException si el archivo no se encuentra o ocurre un error de lectura/parseo
     */
    public List<Pregunta> cargarPreguntas() {

        try {

            InputStream inputStream =
                    getClass()
                            .getClassLoader()
                            .getResourceAsStream(
                                    "questions/preguntas.json"
                            );

            if (inputStream == null) {
                throw new RuntimeException(
                        "No se encontró questions/preguntas.json"
                );
            }

            ObjectMapper mapper = new ObjectMapper();

            return mapper.readValue(
                    inputStream,
                    new TypeReference<List<Pregunta>>() {}
            );

        } catch (Exception e) {

            throw new RuntimeException(
                    "Error cargando preguntas",
                    e
            );
        }
    }
}
