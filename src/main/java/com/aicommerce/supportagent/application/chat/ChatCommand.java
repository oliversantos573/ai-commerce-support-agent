package com.aicommerce.supportagent.application.chat;

import java.util.Objects;

public record ChatCommand(String message) {

    public ChatCommand {

        Objects.requireNonNull(message, "Message cannot be null");

        if (message.isBlank()) {
            throw new IllegalArgumentException("Message cannot be blank.");
        }
    }
}