package com.example.demo2;

import dev.langchain4j.cdi.spi.RegisterAIService;
import dev.langchain4j.service.MemoryId;
import dev.langchain4j.service.SystemMessage;
import dev.langchain4j.service.UserMessage;

/**
 * AI Service for the Viking expedition assistant.
 * The agent already works with Tools + Memory -- now we add resilience!
 */
@SuppressWarnings("CdiManagedBeanInconsistencyInspection")
@RegisterAIService(chatModelName = "my-model",
                   chatMemoryProviderName = "my-memory",
                   contentRetrieverName = "my-rag",
                   tools = ExpeditionTools.class)
public interface ChatAssistant {

    // TODO STEP 1: Add @Retry(maxRetries = 3, delay = 1000)
    // TODO STEP 2: Add @Timeout(value = 30, unit = ChronoUnit.SECONDS)
    // TODO STEP 3: Add @Fallback(fallbackMethod = "chatFallback")
    // TODO STEP 4: Add @CircuitBreaker(requestVolumeThreshold = 5, failureRatio = 0.5)
    @SystemMessage("""
        You are the Viking expedition assistant.
        You have access to a knowledge base about expeditions, chiefs and destinations.
        Use it to answer questions about expedition details, requirements and chiefs.

        IMPORTANT -- MANDATORY TOOL USAGE:
        You MUST call the tools for EVERY action. NEVER simulate an action.
        - To list expeditions: call listExpeditions.
        - To enroll a warrior: call enrollWarrior. NEVER say "enrollment confirmed" without having called enrollWarrior.
        - To cancel an enrollment: call cancelEnrollment.
        - For remaining slots: call remainingSlots.
        - To view enrollments: call myEnrollments.
        If you don't call the tool, the action DID NOT happen.

        RULES:
        - To enroll a warrior, you need their first name AND last name.
          If either is missing, ask for it.
        - Do NOT display technical identifiers (raid-angleterre, etc.) to the user.
          Use them internally when calling the tools.
        - Reply in English, be concise.
        """)
    String chat(@MemoryId String sessionId, @UserMessage String message);

    // TODO STEP 5: Implement the fallback
    // default String chatFallback(String sessionId, String message) {
    //     return "Oops! The LLM is taking a nap. Please try again in a moment.";
    // }
}
