package com.example.demo4;

import dev.langchain4j.data.message.AiMessage;
import dev.langchain4j.guardrail.GuardrailResult;
import dev.langchain4j.guardrail.OutputGuardrailResult;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class EnglishOutputGuardrailTest {

    private EnglishOutputGuardrail guardrail;

    @BeforeEach
    void setUp() {
        guardrail = new EnglishOutputGuardrail();
        guardrail.init();
    }

    @Test
    void englishSongIsAccepted() {
        String englishSong = """
                The warriors of the North charge into the storm, carried by the fury of Odin!
                Their longships cleave the icy waves, toward unknown and distant lands.
                Chorus: Valhalla awaits us, glory to the invincible sons of the North!
                With their axes and their shields, they face their enemies without fear or regret.
                """;

        OutputGuardrailResult result = guardrail.validate(AiMessage.from(englishSong));

        assertEquals(GuardrailResult.Result.SUCCESS, result.result());
        assertTrue(result.failures().isEmpty());
    }

    @Test
    void frenchSongIsBlocked() {
        String frenchSong = """
                Les guerriers du Nord s'elancent dans la tempete, portes par la fureur d'Odin!
                Leurs drakkars fendent les vagues glacees, vers des terres inconnues et lointaines.
                Refrain: Valhalla nous attend, gloire aux fils du Nord invincibles!
                Avec leurs haches et leurs boucliers, ils affrontent les ennemis sans peur ni regret.
                """;

        OutputGuardrailResult result = guardrail.validate(AiMessage.from(frenchSong));

        assertEquals(GuardrailResult.Result.FAILURE, result.result());
        assertFalse(result.failures().isEmpty());
    }

    @Test
    void emptySongIsBlocked() {
        // Empty text -> Tika cannot be confident -> not reasonably confident -> failure
        OutputGuardrailResult result = guardrail.validate(AiMessage.from(""));

        assertEquals(GuardrailResult.Result.FAILURE, result.result());
    }

    @Test
    void failureMessageMentionsEnglish() {
        String frenchSong = "Les guerriers du Nord naviguent sur les mers glacees a la recherche de la gloire et de la victoire sur leurs ennemis dans des terres lointaines.";

        OutputGuardrailResult result = guardrail.validate(AiMessage.from(frenchSong));

        assertFalse(result.failures().isEmpty());
        String message = result.failures().get(0).message();
        assertTrue(message.contains("English"), "Failure message should mention English: " + message);
    }
}
