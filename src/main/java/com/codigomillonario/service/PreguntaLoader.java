package com.codigomillonario.service;

import com.codigomillonario.model.Pregunta;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.InputStream;
import java.util.List;

public class PreguntaLoader {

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