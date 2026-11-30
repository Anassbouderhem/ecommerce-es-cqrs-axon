package net.bouderhem.anass.inventoryservice.events;

import lombok.AllArgsConstructor;
import lombok.Getter;

@AllArgsConstructor @Getter
public class CategoryUpdatedEvent {
    private String categoryId;
    private String name;
    private String description;
}
