package com.aicommerce.supportagent.adapters.outbound.cache;

import com.aicommerce.supportagent.domain.product.Product;
import com.aicommerce.supportagent.domain.shired.port.out.ProductCachePort;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Component;

import java.time.Duration;
import java.util.Optional;
import java.util.UUID;

@Component
public class RedisProductCacheAdapter implements ProductCachePort {

    private static final Logger log =
            LoggerFactory.getLogger(RedisProductCacheAdapter.class);

    private static final String PRODUCT_PREFIX = "product:";

    private static final Duration CACHE_EXPIRATION =
            Duration.ofMinutes(30);

    private final RedisTemplate<String, String> redisTemplate;

    private final ObjectMapper objectMapper;

    public RedisProductCacheAdapter(
            RedisTemplate<String, String> redisTemplate) {

        this.redisTemplate = redisTemplate;

        this.objectMapper = new ObjectMapper();
        this.objectMapper.registerModule(new JavaTimeModule());
    }

    @Override
    public Optional<Product> find(UUID id) {

        String key = generateKey(id);

        log.debug("Searching product [{}] in Redis cache.", id);

        try {

            String json = redisTemplate.opsForValue().get(key);

            if (json == null) {

                log.debug("Product [{}] not found in Redis cache.", id);

                return Optional.empty();
            }

            Product product = objectMapper.readValue(json, Product.class);

            log.info("Product [{}] found in Redis cache.", id);

            return Optional.of(product);

        } catch (Exception ex) {

            log.error("Error reading product [{}] from Redis.", id, ex);

            return Optional.empty();
        }
    }

    @Override
    public void save(Product product) {

        String key = generateKey(product.id());

        try {

            String json = objectMapper.writeValueAsString(product);

            redisTemplate.opsForValue()
                    .set(
                            key,
                            json,
                            CACHE_EXPIRATION
                    );

            log.info(
                    "Product [{}] saved in Redis cache.",
                    product.id()
            );

        } catch (Exception ex) {

            log.error(
                    "Error saving product [{}] to Redis.",
                    product.id(),
                    ex
            );
        }
    }

    private String generateKey(UUID id) {

        return PRODUCT_PREFIX + id;
    }

}