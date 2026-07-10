package com.aicommerce.supportagent.domain.shired.port.out;

import java.util.Optional;

public interface ChatCachePort {

    Optional<String> find(String key);

    void save(String key, String response);

}