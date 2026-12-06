package net.bouderhem.anass.inventoryservice.commands.commands;

import lombok.AllArgsConstructor;
import lombok.Getter;
import org.axonframework.modelling.command.TargetAggregateIdentifier;

@AllArgsConstructor
@Getter
public class CreateProductCommand {
    @TargetAggregateIdentifier
    private String productId;
    private String name;
    private double price;
    private int quantity;
    private String categoryId;
}
