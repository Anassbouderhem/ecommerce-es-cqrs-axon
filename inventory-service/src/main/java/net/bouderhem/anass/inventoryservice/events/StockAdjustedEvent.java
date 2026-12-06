package net.bouderhem.anass.inventoryservice.events;

import lombok.AllArgsConstructor;
import lombok.Getter;

@AllArgsConstructor
@Getter
public class StockAdjustedEvent {
    private String productId;
    private int delta;
    private int newQuantity;
}
