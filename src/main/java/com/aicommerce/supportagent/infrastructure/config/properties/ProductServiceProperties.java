package com.aicommerce.supportagent.infrastructure.config.properties;


import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties(prefix = "services.product")
public record ProductServiceProperties(

        String url

) {
}