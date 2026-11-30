package net.bouderhem.anass.inventoryservice.query.controllers;

import net.bouderhem.anass.inventoryservice.query.dtos.CategoryListResponse;
import net.bouderhem.anass.inventoryservice.query.entities.Category;
import net.bouderhem.anass.inventoryservice.query.queries.GetAllCategoriesQuery;
import org.axonframework.messaging.responsetypes.ResponseTypes;
import org.axonframework.queryhandling.QueryGateway;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.concurrent.CompletableFuture;

@RestController
@RequestMapping("/query/categories")
public class CategoryQueryController {

    private final QueryGateway queryGateway;

    public CategoryQueryController(QueryGateway queryGateway) {
        this.queryGateway = queryGateway;
    }

    @GetMapping
    public CompletableFuture<List<Category>> all() {
        return queryGateway.query(new GetAllCategoriesQuery(null),
                        ResponseTypes.instanceOf(CategoryListResponse.class))
                .thenApply(CategoryListResponse::getCategories);
    }
}
