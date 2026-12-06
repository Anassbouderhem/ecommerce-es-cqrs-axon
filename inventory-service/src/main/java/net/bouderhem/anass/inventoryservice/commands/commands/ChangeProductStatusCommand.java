package net.bouderhem.anass.inventoryservice.commands.commands;

import lombok.AllArgsConstructor;
import lombok.Getter;
import net.bouderhem.anass.inventoryservice.enums.ProductStatus;
import org.axonframework.modelling.command.TargetAggregateIdentifier;

@AllArgsConstructor
@Getter
public class ChangeProductStatusCommand {
    @TargetAggregateIdentifier
    private String productId;
    private ProductStatus status;
}
