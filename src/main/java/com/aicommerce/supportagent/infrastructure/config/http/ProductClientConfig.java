package com.aicommerce.supportagent.infrastructure.config.http;

import com.aicommerce.supportagent.adapters.outbound.product.client.ProductClient;
import com.aicommerce.supportagent.infrastructure.config.properties.ProductServiceProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.support.RestClientAdapter;
import org.springframework.web.service.invoker.HttpServiceProxyFactory;

@Configuration
public class ProductClientConfig {

    @Bean
    ProductClient productClient(ProductServiceProperties properties) {

        RestClient restClient = RestClient.builder()
                .baseUrl(properties.url())
                .build();

        HttpServiceProxyFactory factory =
                HttpServiceProxyFactory
                        .builderFor(RestClientAdapter.create(restClient))
                        .build();

        return factory.createClient(ProductClient.class);

    }

}