package com.aicommerce.supportagent.application.chat;

import com.aicommerce.supportagent.application.agent.AiCommerceAgent;
import com.aicommerce.supportagent.application.chat.command.ChatCommand;
import com.aicommerce.supportagent.application.chat.result.ChatResult;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

@Service
public class ChatService implements ChatUseCase {

    private static final Logger log =
            LoggerFactory.getLogger(ChatService.class);

    private final AiCommerceAgent aiCommerceAgent;

    public ChatService(AiCommerceAgent aiCommerceAgent) {
        this.aiCommerceAgent = aiCommerceAgent;
    }

    @Override
    public ChatResult chat(ChatCommand command) {

        log.info("Starting chat.");

        String response = aiCommerceAgent.chat(command.message());

        return new ChatResult(response);
    }
}