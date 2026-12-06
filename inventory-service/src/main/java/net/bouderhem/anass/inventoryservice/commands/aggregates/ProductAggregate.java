package net.bouderhem.anass.inventoryservice.commands.aggregates;

import lombok.NoArgsConstructor;
import net.bouderhem.anass.inventoryservice.commands.commands.AdjustStockCommand;
import net.bouderhem.anass.inventoryservice.commands.commands.ChangeProductStatusCommand;
import net.bouderhem.anass.inventoryservice.commands.commands.CreateProductCommand;
import net.bouderhem.anass.inventoryservice.commands.commands.UpdateProductCommand;
import net.bouderhem.anass.inventoryservice.enums.ProductStatus;
import net.bouderhem.anass.inventoryservice.events.ProductCreatedEvent;
import net.bouderhem.anass.inventoryservice.events.ProductStatusChangedEvent;
import net.bouderhem.anass.inventoryservice.events.ProductUpdatedEvent;
import net.bouderhem.anass.inventoryservice.events.StockAdjustedEvent;
import org.axonframework.commandhandling.CommandHandler;
import org.axonframework.eventsourcing.EventSourcingHandler;
import org.axonframework.modelling.command.AggregateIdentifier;
import org.axonframework.modelling.command.AggregateLifecycle;
import org.axonframework.spring.stereotype.Aggregate;

@Aggregate
@NoArgsConstructor
public class ProductAggregate {

    @AggregateIdentifier
    private String productId;
    private String name;
    private double price;
    private int quantity;
    private ProductStatus status;
    private String categoryId;

    @CommandHandler
    public ProductAggregate(CreateProductCommand cmd) {
        checkProduct(cmd.getName(), cmd.getPrice(), cmd.getCategoryId());
        if (cmd.getQuantity() < 0)
            throw new IllegalArgumentException("La quantité ne peut pas être négative");
        ProductStatus initial = cmd.getQuantity() > 0
                ? ProductStatus.AVAILABLE : ProductStatus.OUT_OF_STOCK;
        AggregateLifecycle.apply(new ProductCreatedEvent(
                cmd.getProductId(), cmd.getName(), cmd.getPrice(),
                cmd.getQuantity(), initial, cmd.getCategoryId()));
    }

    @EventSourcingHandler
    public void on(ProductCreatedEvent e) {
        this.productId = e.getProductId();
        this.name = e.getName();
        this.price = e.getPrice();
        this.quantity = e.getQuantity();
        this.status = e.getStatus();
        this.categoryId = e.getCategoryId();
    }

    @CommandHandler
    public void handle(UpdateProductCommand cmd) {
        checkProduct(cmd.getName(), cmd.getPrice(), cmd.getCategoryId());
        AggregateLifecycle.apply(new ProductUpdatedEvent(
                cmd.getProductId(), cmd.getName(), cmd.getPrice(), cmd.getCategoryId()));
    }

    @EventSourcingHandler
    public void on(ProductUpdatedEvent e) {
        this.name = e.getName();
        this.price = e.getPrice();
        this.categoryId = e.getCategoryId();
    }



    @CommandHandler
    public void handle(ChangeProductStatusCommand cmd) {
        if (cmd.getStatus() == null)
            throw new IllegalArgumentException("L'état est obligatoire");
        AggregateLifecycle.apply(new ProductStatusChangedEvent(
                cmd.getProductId(), cmd.getStatus()));
    }

    @EventSourcingHandler
    public void on(ProductStatusChangedEvent e) {
        this.status = e.getStatus();
    }

    @CommandHandler
    public void handle(AdjustStockCommand cmd) {
        if (status == ProductStatus.DISCONTINUED)
            throw new IllegalStateException("Produit abandonné : stock non modifiable");
        int newQuantity = quantity + cmd.getDelta();
        if (newQuantity < 0)
            throw new IllegalStateException("Stock insuffisant (disponible : " + quantity + ")");

        AggregateLifecycle.apply(new StockAdjustedEvent(
                cmd.getProductId(), cmd.getDelta(), newQuantity));

        if (newQuantity == 0 && status == ProductStatus.AVAILABLE) {
            AggregateLifecycle.apply(new ProductStatusChangedEvent(
                    cmd.getProductId(), ProductStatus.OUT_OF_STOCK));
        } else if (newQuantity > 0 && status == ProductStatus.OUT_OF_STOCK) {
            AggregateLifecycle.apply(new ProductStatusChangedEvent(
                    cmd.getProductId(), ProductStatus.AVAILABLE));
        }
    }

    @EventSourcingHandler
    public void on(StockAdjustedEvent e) {
        this.quantity = e.getNewQuantity();
    }

    private void checkProduct(String name, double price, String categoryId) {
        if (name == null || name.isBlank())
            throw new IllegalArgumentException("Le nom du produit est obligatoire");
        if (price <= 0)
            throw new IllegalArgumentException("Le prix doit être positif");
        if (categoryId == null || categoryId.isBlank())
            throw new IllegalArgumentException("La catégorie est obligatoire");
    }
}
