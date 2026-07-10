package com.aicommerce.supportagent.adapters.outbound.product.client;

import com.aicommerce.supportagent.adapters.outbound.product.dto.ProductResponse;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.service.annotation.GetExchange;
import org.springframework.web.service.annotation.HttpExchange;

import java.util.UUID;

@HttpExchange("/api/v1/products")
public interface ProductClient {

    @GetExchange("/{id}")
    ProductResponse findById(@PathVariable("id") UUID id);

}