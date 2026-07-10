package com.aicommerce.supportagent.adapters.outbound.product;

import com.aicommerce.supportagent.adapters.outbound.product.dto.ProductResponse;
import com.aicommerce.supportagent.domain.product.Product;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Component
public class ProductMapper {

    private static final Logger log = LoggerFactory.getLogger(ProductMapper.class);

    public Product toDomain(ProductResponse response) {

        log.debug("Mapping ProductResponse to Product domain.");

        long start = System.currentTimeMillis();

        Product product = new Product(
                response.id(),
                response.sku(),
                response.name(),
                response.description(),
                response.status(),
                response.createdAt(),
                response.updatedAt()
        );

        long elapsed = System.currentTimeMillis() - start;

        log.debug("Product mapped successfully in {} ms.", elapsed);

        return product;
    }

}