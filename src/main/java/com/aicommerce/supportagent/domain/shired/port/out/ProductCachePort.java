package com.aicommerce.supportagent.domain.shired.port.out;

import com.aicommerce.supportagent.domain.product.Product;

import java.util.Optional;
import java.util.UUID;

/**
 * Outbound port responsible for product cache operations.
 *
 * This port keeps the domain/application layer
 * independent from the cache technology.
 *
 * The implementation can be Redis, Hazelcast,
 * Caffeine or another cache provider.
 */
public interface ProductCachePort {


    /**
     * Finds a product in cache.
     *
     * @param id product identifier
     * @return cached product if exists
     */
    Optional<Product> find(UUID id);



    /**
     * Saves a product in cache.
     *
     * @param product product to cache
     */
    void save(Product product);

}