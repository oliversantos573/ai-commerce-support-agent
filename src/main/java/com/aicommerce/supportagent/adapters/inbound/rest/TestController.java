package com.aicommerce.supportagent.adapters.inbound.rest;
import com.aicommerce.supportagent.application.product.GetProductUseCase;
import com.aicommerce.supportagent.domain.product.Product;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/test")
public class TestController {

    private final GetProductUseCase getProductUseCase;

    public TestController(GetProductUseCase getProductUseCase) {
        this.getProductUseCase = getProductUseCase;
    }

    @GetMapping("/{id}")
    public Product test(@PathVariable UUID id) {
        return getProductUseCase.execute(id);
    }

}