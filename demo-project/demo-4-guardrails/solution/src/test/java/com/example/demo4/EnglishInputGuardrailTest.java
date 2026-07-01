package com.example.demo4;

import dev.langchain4j.data.message.UserMessage;
import dev.langchain4j.guardrail.GuardrailResult;
import dev.langchain4j.guardrail.InputGuardrailResult;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class EnglishInputGuardrailTest {

    private EnglishInputGuardrail guardrail;

    @BeforeEach
    void setUp() {
        guardrail = new EnglishInputGuardrail();
        guardrail.init();
    }

    @Test
    void englishRequestIsAccepted() {
        InputGuardrailResult result = guardrail.validate(
                UserMessage.from("Sing the exploits of Erik the Red, great warrior of the North. Tell of his epic battles and his voyages to Vinland."));

        assertEquals(GuardrailResult.Result.SUCCESS, result.result());
        assertTrue(result.failures().isEmpty());
    }

    @Test
    void frenchRequestIsBlocked() {
        InputGuardrailResult result = guardrail.validate(
                UserMessage.from("Chante-moi une chanson sur le grand guerrier viking Erik le Rouge et ses batailles epiques a travers les mers du nord."));

        assertEquals(GuardrailResult.Result.FAILURE, result.result());
        assertFalse(result.failures().isEmpty());
    }

    @Test
    void failureMessageIsInEnglish() {
        InputGuardrailResult result = guardrail.validate(
                UserMessage.from("Pouvez-vous chanter les exploits du grand guerrier viking et ses batailles legendaires a travers les mers du nord?"));

        assertFalse(result.failures().isEmpty());
        String message = result.failures().get(0).message();
        assertTrue(message.contains("English"), "Failure message should mention English: " + message);
    }

    @Test
    void shortOrAmbiguousTextIsAccepted() {
        // Tika cannot be confident about very short texts -> benefit of the doubt
        InputGuardrailResult result = guardrail.validate(UserMessage.from("Odin"));

        assertEquals(GuardrailResult.Result.SUCCESS, result.result());
    }
}
