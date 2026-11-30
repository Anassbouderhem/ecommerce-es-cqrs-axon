package net.bouderhem.anass.inventoryservice.query.dtos;

import lombok.AllArgsConstructor;
import lombok.Getter;
import net.bouderhem.anass.inventoryservice.query.entities.Category;

import java.util.List;

@AllArgsConstructor @Getter
public class CategoryListResponse {
    private List<Category> categories;
}
