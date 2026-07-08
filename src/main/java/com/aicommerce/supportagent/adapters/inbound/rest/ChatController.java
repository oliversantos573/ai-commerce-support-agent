package com.aicommerce.supportagent.adapters.inbound.rest;

import com.aicommerce.supportagent.adapters.inbound.rest.dto.ChatRequest;
import com.aicommerce.supportagent.adapters.inbound.rest.dto.ChatResponse;
import com.aicommerce.supportagent.application.chat.ChatCommand;
import com.aicommerce.supportagent.application.chat.ChatResult;
import com.aicommerce.supportagent.application.chat.ChatUseCase;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/chat")
public class ChatController {

    private final ChatUseCase chatUseCase;

    public ChatController(ChatUseCase chatUseCase) {
        this.chatUseCase = chatUseCase;
    }

    @PostMapping
    public ChatResponse chat(@Valid @RequestBody ChatRequest request) {

        ChatCommand command = new ChatCommand(request.message());

        ChatResult result = chatUseCase.chat(command);

        return new ChatResponse(result.response());
    }

}