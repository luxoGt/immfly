package com.challenge.immfly.object.mother;

import com.challenge.immfly.domain.model.Money;
import com.challenge.immfly.domain.model.Product;

import java.math.BigDecimal;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.UUID;

public class ProductBuilder {

    private UUID id = UUID.randomUUID();
    private String name = "a-prod-name";
    private Integer stock = 0;
    private URI imageUrl = new URI("http://www.a-url.com");
    private UUID categoryId = UUID.randomUUID();
    private Money money = new Money("EUR", BigDecimal.TEN);

    private ProductBuilder() throws URISyntaxException {
    }

    public ProductBuilder withId(UUID id) {
        this.id = id;
        return this;
    }

    public ProductBuilder withName(String name) {
        this.name = name;
        return this;
    }

    public ProductBuilder withStock(Integer stock) {
        this.stock = stock;
        return this;
    }

    public ProductBuilder withImageUrl(URI imageUrl) {
        this.imageUrl = imageUrl;
        return this;
    }

    public ProductBuilder withCategoryId(UUID categoryId) {
        this.categoryId = categoryId;
        return this;
    }

    public ProductBuilder withMoney( Money money) {
        this.money = money;
        return this;
    }

    public static ProductBuilder builder() throws URISyntaxException {return new ProductBuilder();}

    public Product build() {
        return new Product(this.id,
                this.name,
                this.stock,
                this.imageUrl,
                this.categoryId,
                this.money);
    }
}
