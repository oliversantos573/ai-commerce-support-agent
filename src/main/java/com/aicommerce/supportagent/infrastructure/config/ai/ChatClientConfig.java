package com.aicommerce.supportagent.infrastructure.config.ai;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.model.ChatModel;
import org.springframework.ai.tool.ToolCallback;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ChatClientConfig {

    @Bean
    public ChatClient chatClient(ChatModel chatModel,
                                 ToolCallback[] toolCallbacks) {

        return ChatClient.builder(chatModel)
                .defaultTools(toolCallbacks)
                .build();
    }

}