package net.bouderhem.anass.inventoryservice.commands.controllers;

import net.bouderhem.anass.inventoryservice.commands.commands.AdjustStockCommand;
import net.bouderhem.anass.inventoryservice.commands.commands.ChangeProductStatusCommand;
import net.bouderhem.anass.inventoryservice.commands.commands.CreateProductCommand;
import net.bouderhem.anass.inventoryservice.commands.commands.UpdateProductCommand;
import net.bouderhem.anass.inventoryservice.commands.dtos.ProductRequestDTO;
import net.bouderhem.anass.inventoryservice.enums.ProductStatus;
import org.axonframework.commandhandling.gateway.CommandGateway;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;

@RestController
@RequestMapping("/commands/products")
public class ProductCommandController {
    private final CommandGateway commandGateway;

    public ProductCommandController(CommandGateway commandGateway) {
        this.commandGateway = commandGateway;
    }

    @PostMapping("/create")
    public CompletableFuture<String> create(@RequestBody ProductRequestDTO r) {
        return commandGateway.send(new CreateProductCommand(
                UUID.randomUUID().toString(), r.name(), r.price(), r.quantity(), r.categoryId()));
    }

    @PutMapping("/update/{id}")
    public CompletableFuture<String> update(@PathVariable String id, @RequestBody ProductRequestDTO r) {
        return commandGateway.send(new UpdateProductCommand(
                id, r.name(), r.price(), r.categoryId()));
    }

    @PutMapping("/status/{id}")
    public CompletableFuture<String> changeStatus(@PathVariable String id, @RequestParam ProductStatus status) {
        return commandGateway.send(new ChangeProductStatusCommand(id, status));
    }

    @PutMapping("/stock/{id}")
    public CompletableFuture<String> adjustStock(@PathVariable String id, @RequestParam int delta) {
        return commandGateway.send(new AdjustStockCommand(id, delta));
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<String> handleException(Exception e) {
        return ResponseEntity.internalServerError().body(e.getMessage());
    }
}
