package com.aicommerce.supportagent.application.chat;

import com.aicommerce.supportagent.domain.prompt.Prompt;
import com.aicommerce.supportagent.domain.shired.port.out.ChatModelPort;
import org.springframework.stereotype.Service;

@Service
public class ChatService implements ChatUseCase {

    private final ChatModelPort chatModelPort;

    public ChatService(ChatModelPort chatModelPort) {
        this.chatModelPort = chatModelPort;
    }

    @Override
    public ChatResult chat(ChatCommand command) {

        Prompt prompt = new Prompt(command.message());

        String response = chatModelPort.chat(prompt);

        return new ChatResult(response);
    }
}