package net.bouderhem.anass.inventoryservice.commands.commands;

import lombok.AllArgsConstructor;
import lombok.Getter;
import org.axonframework.modelling.command.TargetAggregateIdentifier;

@AllArgsConstructor
@Getter
public class AdjustStockCommand {
    @TargetAggregateIdentifier
    private String productId;
    private int delta;
}
