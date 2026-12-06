package net.bouderhem.anass.inventoryservice.query.controllers;

import net.bouderhem.anass.inventoryservice.query.dtos.ProductListResponse;
import net.bouderhem.anass.inventoryservice.query.entities.Product;
import net.bouderhem.anass.inventoryservice.query.queries.GetAllProductsQuery;
import net.bouderhem.anass.inventoryservice.query.queries.GetProductByIdQuery;
import org.axonframework.messaging.responsetypes.ResponseTypes;
import org.axonframework.queryhandling.QueryGateway;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.concurrent.CompletableFuture;

@RestController
@RequestMapping("/query")
public class ProductQueryController {
    private final QueryGateway queryGateway;

    public ProductQueryController(QueryGateway queryGateway) {
        this.queryGateway = queryGateway;
    }

    @GetMapping("/products")
    public CompletableFuture<List<Product>> all() {
        return queryGateway.query(new GetAllProductsQuery(null),
                        ResponseTypes.instanceOf(ProductListResponse.class))
                .thenApply(ProductListResponse::products);
    }

    @GetMapping("/products/{id}")
    public CompletableFuture<Product> byId(@PathVariable String id) {
        return queryGateway.query(new GetProductByIdQuery(id),
                ResponseTypes.instanceOf(Product.class));
    }
}
