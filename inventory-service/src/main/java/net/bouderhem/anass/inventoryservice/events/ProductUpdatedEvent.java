package net.bouderhem.anass.inventoryservice.events;

import lombok.AllArgsConstructor;
import lombok.Getter;

@AllArgsConstructor
@Getter
public class ProductUpdatedEvent {
    private String productId;
    private String name;
    private double price;
    private String categoryId;
}
