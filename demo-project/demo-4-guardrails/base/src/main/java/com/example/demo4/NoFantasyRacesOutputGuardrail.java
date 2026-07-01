package com.example.demo4;

import dev.langchain4j.data.message.AiMessage;
import dev.langchain4j.guardrail.OutputGuardrail;
import dev.langchain4j.guardrail.OutputGuardrailResult;
import jakarta.enterprise.context.ApplicationScoped;

import java.util.Set;

/**
 * Output guardrail that rejects generated songs mentioning fantasy races.
 * Ensures the LLM has not slipped dwarves or elves into the Viking song.
 */
@ApplicationScoped
public class NoFantasyRacesOutputGuardrail implements OutputGuardrail {

    private static final Set<String> FORBIDDEN_WORDS = Set.of(
            "dwarf", "dwarves", "elf", "elves"
    );

    @Override
    public OutputGuardrailResult validate(AiMessage responseFromLLM) {
        // TODO: Get the AI response text with responseFromLLM.text()
        // TODO: Check if it contains any FORBIDDEN_WORDS (case-insensitive)
        // TODO: Return failure("The skald's song must not mention dwarves or elves! This is a pure Viking saga.") if a forbidden word is found
        // TODO: Return success() otherwise
        return success();
    }
}
