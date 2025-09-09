package com.rag.gemini_rag.utils;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class UtilsTest {

    @Test
    public void testCleanRawJsonWithCodeBlock() {
        String rawResponse = "```json\n{\"key\": \"value\"}\n```";
        String expected = "{\"key\": \"value\"}";
        assertEquals(expected, Utils.cleanRawJson(rawResponse));
    }

    @Test
    public void testCleanRawJsonWithCodeBlockAndWhitespace() {
        String rawResponse = "  ```json\n{\"key\": \"value\"}\n```  ";
        String expected = "{\"key\": \"value\"}";
        assertEquals(expected, Utils.cleanRawJson(rawResponse));
    }

    @Test
    public void testCleanRawJsonWithCleanString() {
        String rawResponse = "{\"key\": \"value\"}";
        String expected = "{\"key\": \"value\"}";
        assertEquals(expected, Utils.cleanRawJson(rawResponse));
    }

    @Test
    public void testCleanRawJsonWithNull() {
        String rawResponse = null;
        String expected = "";
        assertEquals(expected, Utils.cleanRawJson(rawResponse));
    }

    @Test
    public void testCleanRawJsonWithEmptyString() {
        String rawResponse = "";
        String expected = "";
        assertEquals(expected, Utils.cleanRawJson(rawResponse));
    }

    @Test
    public void testCleanRawJsonWithBlankString() {
        String rawResponse = "   ";
        String expected = "";
        assertEquals(expected, Utils.cleanRawJson(rawResponse));
    }
}
