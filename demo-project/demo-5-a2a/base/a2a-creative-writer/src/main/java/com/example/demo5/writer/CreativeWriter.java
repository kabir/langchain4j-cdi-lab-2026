package com.example.demo5.writer;

import jakarta.enterprise.context.ApplicationScoped;

// TODO 1 : Add the imports:
//   import dev.langchain4j.cdi.spi.RegisterAIService;
//   import dev.langchain4j.service.UserMessage;
//   import dev.langchain4j.service.V;

// TODO 2 : Annotate the interface with @RegisterAIService to make it injectable via CDI:
//   @RegisterAIService(chatModelName = "ollama", scope = ApplicationScoped.class)
public interface CreativeWriter {

    // TODO 3 : Annotate the method with @UserMessage:
    //   @UserMessage("""
    //           You are a Norse skald, a Viking bard who crafts mighty sagas of glory, battle, and adventure.
    //           Forge a short saga no more than 3 sentences around the given topic, in the spirit of the Viking age.
    //           Return only the saga in English and nothing else.
    //           The topic is {{topic}}.
    //           """)
    // TODO 4 : Add @V("topic") before the parameter
    String generateStory(String topic);
}
