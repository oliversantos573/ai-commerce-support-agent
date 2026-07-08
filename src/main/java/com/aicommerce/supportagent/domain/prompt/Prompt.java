package com.aicommerce.supportagent.domain.prompt;

import java.util.Objects;

public record Prompt(String text) {

    public Prompt {

        Objects.requireNonNull(text, "Prompt cannot be null");

        if (text.isBlank()) {
            throw new IllegalArgumentException("Prompt cannot be blank.");
        }
    }
}