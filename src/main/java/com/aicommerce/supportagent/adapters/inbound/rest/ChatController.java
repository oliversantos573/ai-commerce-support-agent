package com.aicommerce.supportagent.adapters.inbound.rest;

import com.aicommerce.supportagent.adapters.inbound.rest.dto.ChatRequest;
import com.aicommerce.supportagent.adapters.inbound.rest.dto.ChatResponse;
import com.aicommerce.supportagent.application.chat.ChatUseCase;
import com.aicommerce.supportagent.application.chat.command.ChatCommand;
import com.aicommerce.supportagent.application.chat.result.ChatResult;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/chat")
public class ChatController {

    private static final Logger log = LoggerFactory.getLogger(ChatController.class);

    private final ChatUseCase chatUseCase;

    public ChatController(ChatUseCase chatUseCase) {
        this.chatUseCase = chatUseCase;
    }

    @PostMapping
    public ChatResponse chat(@RequestBody ChatRequest request) {

        log.info("Chat request received.");

        long start = System.currentTimeMillis();

        try {

            ChatResult result = chatUseCase.chat(
                    new ChatCommand(request.message())
            );

            long elapsed = System.currentTimeMillis() - start;

            log.info("Chat request completed successfully in {} ms.", elapsed);

            return new ChatResponse(result.response());

        } catch (Exception ex) {

            long elapsed = System.currentTimeMillis() - start;

            log.error("Error processing chat request after {} ms.", elapsed, ex);

            throw ex;
        }
    }
}