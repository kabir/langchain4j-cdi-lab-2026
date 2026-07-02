package com.example.demo5.orchestrator;

import dev.langchain4j.cdi.spi.RegisterA2AAgent;
import dev.langchain4j.service.V;

// TODO - STEP 1 : Annotate this interface with @RegisterA2AAgent.
// LangChain4j-CDI will automatically create the CDI proxy that calls the remote A2A agent.
// The a2aServerUrl property is resolved via MicroProfile Config (microprofile-config.properties).
//
// @RegisterA2AAgent(
//         name = "creative-writer",
//         a2aServerUrl = "${a2a.creative-writer.url}",
//         outputKey = "story",
//         description = "Generate a Norse saga based on the given topic")
public interface A2ACreativeWriter {

    String generateStory(@V("topic") String topic);
}
