package net.bouderhem.anass.inventoryservice.events;

import lombok.AllArgsConstructor;
import lombok.Getter;
import net.bouderhem.anass.inventoryservice.enums.ProductStatus;

@AllArgsConstructor
@Getter
public class ProductCreatedEvent {
    private String productId;
    private String name;
    private double price;
    private int quantity;
    private ProductStatus status;
    private String categoryId;
}
