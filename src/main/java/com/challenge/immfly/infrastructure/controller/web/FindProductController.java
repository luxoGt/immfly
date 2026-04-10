package com.challenge.immfly.infrastructure.controller.web;

import com.challenge.immfly.application.FindProductUseCase;
import com.challenge.immfly.domain.model.Product;
import com.challenge.immfly.infrastructure.controller.web.response.MoneyDto;
import com.challenge.immfly.infrastructure.controller.web.response.ProductResponse;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;
import java.util.UUID;

import static org.springframework.http.MediaType.APPLICATION_JSON_VALUE;

@RestController
@AllArgsConstructor
@RequestMapping(value = "/api/v1/products", produces = APPLICATION_JSON_VALUE)
public class FindProductController {

    private final FindProductUseCase findProductUseCase;

    @GetMapping("/{productId}")
    @ResponseStatus(HttpStatus.OK)
    public ProductResponse findProduct(@PathVariable("productId") @NotNull UUID productId) {
        final Product product = findProductUseCase.findByProductId(productId);
        return new ProductResponse(product.id(),
                product.name(),
                product.stock(),
                product.imageUrl(),
                toMoney(product));
    }

    @GetMapping
    @ResponseStatus(HttpStatus.OK)
    public List<ProductResponse> findProducts(@RequestParam(value = "categoryId") @NotNull UUID categoryId) {
        List<Product> products = findProductUseCase.findByCategoryId(categoryId);
        return products.stream()
                .map(product -> new ProductResponse(product.id(),
                        product.name(),
                        product.stock(),
                        product.imageUrl(),
                        toMoney(product)))
                .toList();
    }

    private MoneyDto toMoney(Product product) {
        return new MoneyDto(product.money().currency(),
                product.money().price());
    }
}
