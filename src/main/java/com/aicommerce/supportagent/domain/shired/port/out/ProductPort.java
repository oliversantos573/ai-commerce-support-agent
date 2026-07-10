package com.aicommerce.supportagent.domain.shired.port.out;

import com.aicommerce.supportagent.domain.product.Product;

import java.util.UUID;

public interface ProductPort {

    Product findById(UUID id);

}