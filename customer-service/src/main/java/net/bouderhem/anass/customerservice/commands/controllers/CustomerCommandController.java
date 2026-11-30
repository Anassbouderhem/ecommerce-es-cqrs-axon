package net.bouderhem.anass.customerservice.commands.controllers;

import net.bouderhem.anass.customerservice.commands.commands.CreateCustomerCommand;
import net.bouderhem.anass.customerservice.commands.commands.DeleteCustomerCommand;
import net.bouderhem.anass.customerservice.commands.commands.UpdateCustomerCommand;
import net.bouderhem.anass.customerservice.commands.dtos.CustomerRequestDTO;
import org.axonframework.commandhandling.gateway.CommandGateway;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;


@RestController
@RequestMapping("/commands/customers")
public class CustomerCommandController {

    private final CommandGateway commandGateway;

    public CustomerCommandController(CommandGateway commandGateway) {
        this.commandGateway = commandGateway;
    }

    @PostMapping("/create")
    public CompletableFuture<String> create(@RequestBody CustomerRequestDTO r) {
        return commandGateway.send(new CreateCustomerCommand(
                UUID.randomUUID().toString(),
                r.name(), r.address(), r.email(), r.phone()));
    }

    @PutMapping("/update/{id}")
    public CompletableFuture<String> update(@PathVariable String id,
                                            @RequestBody CustomerRequestDTO r) {
        return commandGateway.send(new UpdateCustomerCommand(
                id, r.name(), r.address(), r.email(), r.phone()));
    }

    @DeleteMapping("/delete/{id}")
    public CompletableFuture<String> delete(@PathVariable String id) {
        return commandGateway.send(new DeleteCustomerCommand(id));
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<String> handleException(Exception e) {
        return ResponseEntity.internalServerError().body(e.getMessage());
    }
}