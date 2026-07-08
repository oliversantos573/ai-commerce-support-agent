package com.aicommerce.supportagent.adapters.outbound.ai;

import com.aicommerce.supportagent.domain.prompt.Prompt;
import com.aicommerce.supportagent.domain.shired.port.out.ChatModelPort;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Component;

@Component
public class OllamaChatAdapter implements ChatModelPort {

    private final ChatClient chatClient;

    public OllamaChatAdapter(ChatClient chatClient) {
        this.chatClient = chatClient;
    }

    @Override
    public String chat(Prompt prompt) {

        return chatClient
                .prompt()
                .user(prompt.text())
                .call()
                .content();
    }
}