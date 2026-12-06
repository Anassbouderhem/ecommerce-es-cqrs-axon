package net.bouderhem.anass.inventoryservice.commands.commands;

import lombok.AllArgsConstructor;
import lombok.Getter;
import org.axonframework.modelling.command.TargetAggregateIdentifier;

@AllArgsConstructor
@Getter
public class UpdateProductCommand {
    @TargetAggregateIdentifier
    private String productId;
    private String name;
    private double price;
    private String categoryId;
}
