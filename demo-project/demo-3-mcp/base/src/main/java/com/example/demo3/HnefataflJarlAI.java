package com.example.demo3;

// TODO: Import the necessary LangChain4j annotations
// import dev.langchain4j.cdi.spi.RegisterAIService;
// import dev.langchain4j.service.SystemMessage;
// import dev.langchain4j.service.UserMessage;

/**
 * TODO: AI agent that hosts a Hnefatafl game at the Grand Thing of the Northern warriors.
 *
 * To complete:
 * 1. Annotate with @RegisterAIService(chatModelName = "mistral", toolProviderName = "mcp")
 * 2. Define the play() method with @SystemMessage and @UserMessage
 * 3. The @SystemMessage should describe the Jarl's role and the Hnefatafl rules
 */
@SuppressWarnings("CdiManagedBeanInconsistencyInspection")
// TODO: Add the @RegisterAIService annotation with chatModelName and toolProviderName
public interface HnefataflJarlAI {

    // TODO: Add the @SystemMessage annotation with the Jarl of the Thing prompt
    // Hint: Ragnar the Skald, "The Grand Thing", Hnefatafl rules
    // IMPORTANT: Each cast must be displayed with the format:
    // RUNES: [X, Y]
    // TOTAL: [sum]
    // FATE: [what happened]
    // He casts with roll(numberOfDice=2)
    String play(/* TODO: Add the @UserMessage annotation */ String playerAction);
}
