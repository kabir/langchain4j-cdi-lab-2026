package com.example.demo5.orchestrator;

import dev.langchain4j.cdi.spi.RegisterLoopAgent;
import dev.langchain4j.service.V;

// TODO - STEP 5 : Annotate this interface with @RegisterLoopAgent.
// This annotation entirely replaces the AgenticServices.loopBuilder() block in OrchestratorService.
// exitConditionName references the @Named("scoreExitCondition") bean created in STEP 4.
// subAgentNames lists the agents executed at each iteration (scorer then editor).
//
// @RegisterLoopAgent(
//         name = "style-review-loop",
//         subAgentNames = {"style-scorer", "style-editor"},
//         maxIterations = 5,
//         exitConditionName = "scoreExitCondition",
//         exitConditionDescription = "Exit when the story score reaches 0.8 or higher")
public interface StyleReviewLoop {

    String refineStory(@V("story") String story, @V("style") String style);
}
