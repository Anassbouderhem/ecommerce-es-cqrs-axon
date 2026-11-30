package net.bouderhem.anass.inventoryservice.query.handlers;

import net.bouderhem.anass.inventoryservice.events.CategoryCreatedEvent;
import net.bouderhem.anass.inventoryservice.events.CategoryDeletedEvent;
import net.bouderhem.anass.inventoryservice.events.CategoryUpdatedEvent;
import net.bouderhem.anass.inventoryservice.query.dtos.CategoryListResponse;
import net.bouderhem.anass.inventoryservice.query.entities.Category;
import net.bouderhem.anass.inventoryservice.query.queries.GetAllCategoriesQuery;
import net.bouderhem.anass.inventoryservice.query.repository.CategoryRepository;
import org.axonframework.eventhandling.EventHandler;
import org.axonframework.queryhandling.QueryHandler;
import org.springframework.stereotype.Component;

@Component
public class CategoryEventHandler {

    private final CategoryRepository repository;

    public CategoryEventHandler(CategoryRepository repository) {
        this.repository = repository;
    }

    @EventHandler
    public void on(CategoryCreatedEvent e) {
        repository.save(new Category(e.getCategoryId(), e.getName(), e.getDescription()));
    }

    @EventHandler
    public void on(CategoryUpdatedEvent e) {
        repository.findById(e.getCategoryId()).ifPresent(c -> {
            c.setName(e.getName());
            c.setDescription(e.getDescription());
            repository.save(c);
        });
    }

    @EventHandler
    public void on(CategoryDeletedEvent e) {
        repository.deleteById(e.getCategoryId());
    }

    @QueryHandler
    public CategoryListResponse handle(GetAllCategoriesQuery q) {
        return new CategoryListResponse(repository.findAll());
    }
}