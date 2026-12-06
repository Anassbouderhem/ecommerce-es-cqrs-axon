package net.bouderhem.anass.inventoryservice.query.dtos;

import lombok.AllArgsConstructor;
import lombok.Getter;
import net.bouderhem.anass.inventoryservice.query.entities.Product;

import java.util.List;


public record ProductListResponse (List<Product> products) {}

