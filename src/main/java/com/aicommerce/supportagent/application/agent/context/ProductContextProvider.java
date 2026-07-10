package com.aicommerce.supportagent.application.agent.context;

import com.aicommerce.supportagent.application.product.GetProductUseCase;
import com.aicommerce.supportagent.domain.product.Product;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Component;

import java.time.Duration;
import java.util.UUID;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

@Component
public class ProductContextProvider {

    private static final Logger log =
            LoggerFactory.getLogger(ProductContextProvider.class);

    private static final Pattern UUID_PATTERN = Pattern.compile(
            "[0-9a-fA-F]{8}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{12}"
    );

    private static final Duration CACHE_TTL = Duration.ofMinutes(10);

    private final GetProductUseCase getProductUseCase;
    private final RedisTemplate<String, Product> redisTemplate;

    public ProductContextProvider(GetProductUseCase getProductUseCase,
                                  RedisTemplate<String, Product> redisTemplate) {
        this.getProductUseCase = getProductUseCase;
        this.redisTemplate = redisTemplate;
    }

    public String enrich(String message) {

        Matcher matcher = UUID_PATTERN.matcher(message);

        if (!matcher.find()) {
            return message;
        }

        UUID productId = UUID.fromString(matcher.group());
        String cacheKey = "product:" + productId;

        Product product = redisTemplate.opsForValue().get(cacheKey);

        if (product != null) {
            log.info("Redis HIT [{}]", productId);
        } else {
            log.info("Redis MISS [{}]", productId);
            product = getProductUseCase.execute(productId);
            redisTemplate.opsForValue().set(cacheKey, product, CACHE_TTL);
        }

        return """
                ==========================
                PRODUCT CONTEXT
                ==========================

                Id: %s
                Name: %s
                SKU: %s
                Description: %s
                Status: %s
                Created At: %s
                Updated At: %s

                ==========================
                USER QUESTION
                ==========================

                %s
                """.formatted(
                product.id(),
                product.name(),
                product.sku(),
                product.description(),
                product.status(),
                product.createdAt(),
                product.updatedAt(),
                message
        );
    }
}
