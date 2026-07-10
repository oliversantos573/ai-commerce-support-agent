package com.aicommerce.supportagent.application.product;

import com.aicommerce.supportagent.domain.product.Product;

import java.util.UUID;

public interface GetProductUseCase {

    Product execute(UUID id);

}