package net.bouderhem.anass.inventoryservice.query.queries;

import lombok.AllArgsConstructor;
import lombok.Getter;

@AllArgsConstructor
@Getter
public class GetAllProductsQuery {
    private String filter;
}
