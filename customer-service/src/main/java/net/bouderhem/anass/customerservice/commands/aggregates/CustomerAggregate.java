package net.bouderhem.anass.customerservice.commands.aggregates;

import lombok.NoArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import net.bouderhem.anass.customerservice.commands.commands.CreateCustomerCommand;
import net.bouderhem.anass.customerservice.commands.commands.DeleteCustomerCommand;
import net.bouderhem.anass.customerservice.commands.commands.UpdateCustomerCommand;
import net.bouderhem.anass.customerservice.events.CustomerCreatedEvent;
import net.bouderhem.anass.customerservice.events.CustomerDeletedEvent;
import net.bouderhem.anass.customerservice.events.CustomerUpdatedEvent;
import org.axonframework.commandhandling.CommandHandler;
import org.axonframework.eventsourcing.EventSourcingHandler;
import org.axonframework.modelling.command.AggregateIdentifier;
import org.axonframework.modelling.command.AggregateLifecycle;
import org.axonframework.spring.stereotype.Aggregate;

@Slf4j
@Aggregate
@NoArgsConstructor
public class CustomerAggregate {

    @AggregateIdentifier
    private String customerId;
    private String name;
    private String address;
    private String email;
    private String phone;

    @CommandHandler
    public CustomerAggregate(CreateCustomerCommand cmd) {
        log.info("************ CreateCustomerCommand Received ***********");
        validate(cmd.getName(), cmd.getEmail());
        AggregateLifecycle.apply(new CustomerCreatedEvent(
                cmd.getCustomerId(), cmd.getName(), cmd.getAddress(),
                cmd.getEmail(), cmd.getPhone()));
    }

    @EventSourcingHandler
    public void on(CustomerCreatedEvent event) {
        log.info("************ CreateCustomerCommand accured ***********");
        this.customerId = event.getCustomerId();
        this.name = event.getName();
        this.address = event.getAddress();
        this.email = event.getEmail();
        this.phone = event.getPhone();
    }

    @CommandHandler
    public void handle(UpdateCustomerCommand cmd) {
        log.info("************ UpdateCustomerCommand Received ***********");
        validate(cmd.getName(), cmd.getEmail());
        AggregateLifecycle.apply(new CustomerUpdatedEvent(
                cmd.getCustomerId(), cmd.getName(), cmd.getAddress(),
                cmd.getEmail(), cmd.getPhone()));
    }

    @EventSourcingHandler
    public void on(CustomerUpdatedEvent event) {
        log.info("************ CustomerUpdatedEvent accured ***********");
        this.name = event.getName();
        this.address = event.getAddress();
        this.email = event.getEmail();
        this.phone = event.getPhone();
    }

    @CommandHandler
    public void handle(DeleteCustomerCommand cmd) {
        log.info("************ DeleteCustomerCommand recieved ***********");
        AggregateLifecycle.apply(new CustomerDeletedEvent(cmd.getCustomerId()));
    }

    @EventSourcingHandler
    public void on(CustomerDeletedEvent event) {
        log.info("************ CustomerDeletedEvent accured ***********");
        AggregateLifecycle.markDeleted();
    }

    private void validate(String name, String email) {
        if (name == null || name.isBlank())
            throw new IllegalArgumentException("Le nom du client est obligatoire");
        if (email == null || !email.contains("@"))
            throw new IllegalArgumentException("Adresse mail invalide");
    }
}