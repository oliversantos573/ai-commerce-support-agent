package com.aicommerce.supportagent.domain.shired.port.out;

import com.aicommerce.supportagent.domain.prompt.Prompt;

public interface ChatModelPort {

    String chat(Prompt prompt);

}