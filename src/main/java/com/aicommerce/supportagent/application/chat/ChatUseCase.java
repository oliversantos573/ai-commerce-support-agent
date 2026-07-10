package com.aicommerce.supportagent.application.chat;

import com.aicommerce.supportagent.application.chat.command.ChatCommand;
import com.aicommerce.supportagent.application.chat.result.ChatResult;

public interface ChatUseCase {

    ChatResult chat(ChatCommand command);

}
