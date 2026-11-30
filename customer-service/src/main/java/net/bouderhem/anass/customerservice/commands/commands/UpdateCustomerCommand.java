package net.bouderhem.anass.customerservice.commands.commands;

import lombok.AllArgsConstructor;
import lombok.Getter;
import org.axonframework.modelling.command.TargetAggregateIdentifier;

@AllArgsConstructor
@Getter
public class UpdateCustomerCommand {
    @TargetAggregateIdentifier
    private String customerId;
    private String name;
    private String address;
    private String email;
    private String phone;
}
