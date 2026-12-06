package net.bouderhem.anass.inventoryservice.events;

import lombok.AllArgsConstructor;
import lombok.Getter;
import net.bouderhem.anass.inventoryservice.enums.ProductStatus;

@AllArgsConstructor
@Getter
public class ProductStatusChangedEvent {
    private String productId;
    private ProductStatus status;
}
