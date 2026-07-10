package com.aicommerce.supportagent.application.agent;

import com.aicommerce.supportagent.application.agent.context.ProductContextProvider;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Component;

@Component
public class AiCommerceAgent {

    private static final Logger log =
            LoggerFactory.getLogger(AiCommerceAgent.class);

    private final ChatClient chatClient;
    private final ProductContextProvider productContextProvider;

    public AiCommerceAgent(ChatClient chatClient,
                           ProductContextProvider productContextProvider) {

        this.chatClient = chatClient;
        this.productContextProvider = productContextProvider;
    }

    public String chat(String message) {

        log.info("Executing AI-Commerce Agent.");

        long start = System.currentTimeMillis();

        String enrichedPrompt = productContextProvider.enrich(message);

        String response = chatClient.prompt()
                .system("""
                        You are the AI-Commerce Support Agent.

                        Rules:

                        - Use ONLY the information provided in the context.
                        - Never invent information.
                        - If the answer is unavailable, clearly say so.
                        - Answer in the same language as the user.
                        - Be concise and professional.
                        """)
                .user(enrichedPrompt)
                .call()
                .content();

        long elapsed = System.currentTimeMillis() - start;

        log.info("AI-Commerce Agent finished in {} ms.", elapsed);

        return response == null ? "" : response;
    }
}