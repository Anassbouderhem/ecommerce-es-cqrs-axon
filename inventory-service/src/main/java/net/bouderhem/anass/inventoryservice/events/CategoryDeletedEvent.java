package net.bouderhem.anass.inventoryservice.events;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class CategoryDeletedEvent {
    private String categoryId;
}
