package net.bouderhem.anass.inventoryservice.commands.aggregates;

import lombok.NoArgsConstructor;
import net.bouderhem.anass.inventoryservice.commands.commands.CreateCategoryCommand;
import net.bouderhem.anass.inventoryservice.commands.commands.DeleteCategoryCommand;
import net.bouderhem.anass.inventoryservice.commands.commands.UpdateCategoryCommand;
import net.bouderhem.anass.inventoryservice.events.CategoryCreatedEvent;
import net.bouderhem.anass.inventoryservice.events.CategoryDeletedEvent;
import net.bouderhem.anass.inventoryservice.events.CategoryUpdatedEvent;
import org.axonframework.commandhandling.CommandHandler;
import org.axonframework.eventsourcing.EventSourcingHandler;
import org.axonframework.modelling.command.AggregateIdentifier;
import org.axonframework.modelling.command.AggregateLifecycle;
import org.axonframework.spring.stereotype.Aggregate;

@Aggregate
@NoArgsConstructor
public class CategoryAggregate {

    @AggregateIdentifier
    private String categoryId;
    private String name;
    private String description;

    @CommandHandler
    public CategoryAggregate(CreateCategoryCommand cmd) {
        checkName(cmd.getName());
        AggregateLifecycle.apply(new CategoryCreatedEvent(
                cmd.getCategoryId(), cmd.getName(), cmd.getDescription()));
    }

    @EventSourcingHandler
    public void on(CategoryCreatedEvent e) {
        this.categoryId = e.getCategoryId();
        this.name = e.getName();
        this.description = e.getDescription();
    }

    @CommandHandler
    public void handle(UpdateCategoryCommand cmd) {
        checkName(cmd.getName());
        AggregateLifecycle.apply(new CategoryUpdatedEvent(
                cmd.getCategoryId(), cmd.getName(), cmd.getDescription()));
    }

    @EventSourcingHandler
    public void on(CategoryUpdatedEvent e) {
        this.name = e.getName();
        this.description = e.getDescription();
    }

    @CommandHandler
    public void handle(DeleteCategoryCommand cmd) {
        AggregateLifecycle.apply(new CategoryDeletedEvent(cmd.getCategoryId()));
    }

    @EventSourcingHandler
    public void on(CategoryDeletedEvent e) {
        AggregateLifecycle.markDeleted();
    }

    private void checkName(String name) {
        if (name == null || name.isBlank())
            throw new IllegalArgumentException("Le nom de la catégorie est obligatoire");
    }
}
