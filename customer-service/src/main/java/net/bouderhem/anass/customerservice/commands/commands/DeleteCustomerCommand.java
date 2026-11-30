package net.bouderhem.anass.customerservice.commands.commands;

import lombok.AllArgsConstructor;
import lombok.Getter;
import org.axonframework.modelling.command.TargetAggregateIdentifier;

@AllArgsConstructor
@Getter
public class DeleteCustomerCommand {
    @TargetAggregateIdentifier
    private String customerId;
}
