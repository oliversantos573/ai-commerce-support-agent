package com.aicommerce.supportagent.application.product;

import com.aicommerce.supportagent.domain.product.Product;
import com.aicommerce.supportagent.domain.shired.port.out.ProductPort;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class GetProductService implements GetProductUseCase {

    private static final Logger log = LoggerFactory.getLogger(GetProductService.class);

    private final ProductPort productPort;

    public GetProductService(ProductPort productPort) {
        this.productPort = productPort;
    }

    @Override
    public Product execute(UUID id) {

        log.info("Searching product [{}].", id);

        long start = System.currentTimeMillis();

        Product product = productPort.findById(id);

        long elapsed = System.currentTimeMillis() - start;

        log.info("Product [{}] retrieved in {} ms.", id, elapsed);

        return product;
    }
}