package net.bouderhem.anass.inventoryservice.query.handlers;

import net.bouderhem.anass.inventoryservice.events.ProductCreatedEvent;
import net.bouderhem.anass.inventoryservice.events.ProductStatusChangedEvent;
import net.bouderhem.anass.inventoryservice.events.ProductUpdatedEvent;
import net.bouderhem.anass.inventoryservice.events.StockAdjustedEvent;
import net.bouderhem.anass.inventoryservice.query.dtos.ProductListResponse;
import net.bouderhem.anass.inventoryservice.query.entities.Product;
import net.bouderhem.anass.inventoryservice.query.queries.GetAllProductsQuery;
import net.bouderhem.anass.inventoryservice.query.queries.GetProductByIdQuery;
import net.bouderhem.anass.inventoryservice.query.repository.ProductRepository;
import org.axonframework.eventhandling.EventHandler;
import org.axonframework.queryhandling.QueryHandler;
import org.springframework.stereotype.Component;

@Component
public class ProductEventHandler {
    private final ProductRepository repository;

    public ProductEventHandler(ProductRepository repository) {
        this.repository = repository;
    }

    @EventHandler
    public void on(ProductCreatedEvent e) {
        repository.save(new Product(e.getProductId(), e.getName(), e.getPrice(),
                e.getQuantity(), e.getStatus(), e.getCategoryId()));
    }

    @EventHandler
    public void on(ProductUpdatedEvent e) {
        repository.findById(e.getProductId()).ifPresent(p -> {
            p.setName(e.getName());
            p.setPrice(e.getPrice());
            p.setCategoryId(e.getCategoryId());
            repository.save(p);
        });
    }

    @EventHandler
    public void on(ProductStatusChangedEvent e) {
        repository.findById(e.getProductId()).ifPresent(p -> {
            p.setStatus(e.getStatus());
            repository.save(p);
        });
    }

    @EventHandler
    public void on(StockAdjustedEvent e) {
        repository.findById(e.getProductId()).ifPresent(p -> {
            p.setQuantity(e.getNewQuantity());
            repository.save(p);
        });
    }

    @QueryHandler
    public ProductListResponse handle(GetAllProductsQuery q) {
        return new ProductListResponse(repository.findAll());
    }

    @QueryHandler
    public Product handle(GetProductByIdQuery q) {
        return repository.findById(q.getId())
                .orElseThrow(() -> new RuntimeException("Produit introuvable"));
    }
}
