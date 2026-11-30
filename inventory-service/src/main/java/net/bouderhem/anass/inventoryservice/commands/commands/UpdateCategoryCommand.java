package net.bouderhem.anass.inventoryservice.commands.commands;

import lombok.AllArgsConstructor;
import lombok.Getter;
import org.axonframework.modelling.command.TargetAggregateIdentifier;

@AllArgsConstructor
@Getter
public class UpdateCategoryCommand {
    @TargetAggregateIdentifier
    private String categoryId;
    private String name;
    private String description;
}
