package com.rag.gemini_rag.utils;

import com.rag.gemini_rag.dto.Reasoning;
import com.rag.gemini_rag.dto.UserMessageAnalysisResult;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class AiJsonParserTest {

    @Test
    void testParseValidJson() {
        String json = "{\"name\":\"John\", \"age\":30}";
        Person person = AiJsonParser.parse(json, Person.class);
        assertEquals("John", person.getName());
        assertEquals(30, person.getAge());
    }

    @Test
    void testParseJsonWithWhitespace() {
        String json = "  {\"name\":\"Jane\", \"age\":25}  ";
        Person person = AiJsonParser.parse(json, Person.class);
        assertEquals("Jane", person.getName());
        assertEquals(25, person.getAge());
    }

    @Test
    void testParseJsonWithMarkdownBlock() {
        String json = "```json\n{\"name\":\"Jake\", \"age\":40}\n```";
        Person person = AiJsonParser.parse(json, Person.class);
        assertEquals("Jake", person.getName());
        assertEquals(40, person.getAge());
    }

    @Test
    void testParseInvalidJson() {
        String json = "{\"name\":\"Invalid\", \"age\":}";
        assertThrows(RuntimeException.class, () -> {
            AiJsonParser.parse(json, Person.class);
        });
    }

    @Test
    void testParseUserMessageAnalysisResult() {
        String json = "{\"category\":\"some-category\",\"sentiment\":\"POSITIVE\",\"isSpammer\":false}";
        UserMessageAnalysisResult result = AiJsonParser.parse(json, UserMessageAnalysisResult.class);
        assertEquals("some-category", result.category());
        assertEquals("POSITIVE", result.sentiment());
        assertFalse(result.isSpammer());
    }

    @Test
    void testParseReasoning() {
        String json = "{\"summary\":\"test summary\",\"postTypeSelection\":\"test selection\"}";
        Reasoning reasoning = AiJsonParser.parse(json, Reasoning.class);
        assertEquals("test summary", reasoning.summary());
        assertEquals("test selection", reasoning.postTypeSelection());
    }

    // Helper class for testing
    private static class Person {
        private String name;
        private int age;

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }

        public int getAge() {
            return age;
        }

        public void setAge(int age) {
            this.age = age;
        }
    }
}
