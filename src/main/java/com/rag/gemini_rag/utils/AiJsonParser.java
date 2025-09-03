package com.rag.gemini_rag.utils;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.rag.gemini_rag.dto.UserMessageAnalysisResult;

public class AiJsonParser {

    private static final ObjectMapper mapper = new ObjectMapper();
//    private static final Logger logger = LoggerFactory.getLogger(AiJsonParser.class);

    public static UserMessageAnalysisResult parse(String rawJson) {
        try {
            JsonNode node = mapper.readTree(Utils.cleanRawJson(rawJson));
            return new UserMessageAnalysisResult(
                    node.get("category").asText(),
                    node.get("sentiment").asText(),
                    node.get("isSpammer").asBoolean()
            );
        } catch (Exception e) {
            throw new RuntimeException("Error parsing AI response: " + rawJson, e);
        }
    }
    /**
     * Parsea una cadena de texto que contiene JSON en un objeto de la clase especificada.
     *
     * @param jsonText El texto devuelto por la IA, que se espera que sea un JSON.
     * @param targetClass La clase a la que se debe convertir el JSON.
     * @param <T> El tipo genérico de la clase de destino.
     * @return Una instancia de targetClass, o null si ocurre un error.
     */
    public static <T> T parse(String jsonText, Class<T> targetClass) {
        // A menudo, la IA envuelve el JSON en bloques de código markdown (```json ... ```)
        // Este código lo limpia antes de parsear.
        String cleanedJson = jsonText.trim().replace("```json", "").replace("```", "").trim();

        try {
            return mapper.readValue(cleanedJson, targetClass);
        } catch (JsonProcessingException e) {
//            logger.error("Error al parsear la respuesta JSON de la IA. Contenido: {}", cleanedJson, e);
            // Podrías lanzar una excepción personalizada aquí para un mejor manejo de errores.
            throw new RuntimeException("Error parsing AI response: " + jsonText, e);
        }
    }
}
