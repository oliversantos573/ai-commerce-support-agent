package com.aicommerce.supportagent.domain.product;

import java.time.Instant;
import java.util.UUID;

public record Product(

        UUID id,
        String sku,
        String name,
        String description,
        String status,
        Instant createdAt,
        Instant updatedAt

) {
}