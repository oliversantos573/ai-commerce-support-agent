package com.aicommerce.supportagent.adapters.outbound.product;

import com.aicommerce.supportagent.adapters.outbound.product.client.ProductClient;
import com.aicommerce.supportagent.domain.product.Product;
import com.aicommerce.supportagent.domain.shired.port.out.ProductPort;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

import java.util.UUID;

@Component
public class ProductServiceAdapter implements ProductPort {

    private static final Logger log = LoggerFactory.getLogger(ProductServiceAdapter.class);

    private final ProductClient client;
    private final ProductMapper mapper;

    public ProductServiceAdapter(ProductClient client,
                                 ProductMapper mapper) {
        this.client = client;
        this.mapper = mapper;
    }

    @Override
    public Product findById(UUID id) {

        log.info("Calling Product Service for product [{}].", id);

        long start = System.currentTimeMillis();

        var response = client.findById(id);

        long elapsed = System.currentTimeMillis() - start;

        log.info("Product Service responded in {} ms.", elapsed);

        Product product = mapper.toDomain(response);

        log.debug("Product successfully mapped to domain object.");

        return product;
    }
}