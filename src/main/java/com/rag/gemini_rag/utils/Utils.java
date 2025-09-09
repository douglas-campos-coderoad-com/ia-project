package com.rag.gemini_rag.utils;

public class Utils {

    public static String cleanRawJson(String rawResponse) {
        if (rawResponse == null || rawResponse.isBlank()) {
            return "";
        }

        String trimmedResponse = rawResponse.trim();
        if (trimmedResponse.startsWith("```")) {
            return trimmedResponse
                    .replaceAll("(?s)```json", "")
                    .replaceAll("(?s)```", "")
                    .trim();
        }

        return trimmedResponse;
    }
}
