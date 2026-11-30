package net.bouderhem.anass.inventoryservice.query.queries;

import lombok.AllArgsConstructor;
import lombok.Getter;

@AllArgsConstructor
@Getter
public class GetAllCategoriesQuery {
    private String filter;
}