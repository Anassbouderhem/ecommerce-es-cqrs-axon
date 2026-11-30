package net.bouderhem.anass.inventoryservice.commands.controllers;


import net.bouderhem.anass.inventoryservice.commands.commands.CreateCategoryCommand;
import net.bouderhem.anass.inventoryservice.commands.commands.DeleteCategoryCommand;
import net.bouderhem.anass.inventoryservice.commands.commands.UpdateCategoryCommand;
import net.bouderhem.anass.inventoryservice.commands.dtos.CategoryRequestDTO;
import org.axonframework.commandhandling.gateway.CommandGateway;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;

@RestController
@RequestMapping("/commands/categories")
public class CategoryCommandController {

    private final CommandGateway commandGateway;

    public CategoryCommandController(CommandGateway commandGateway) {
        this.commandGateway = commandGateway;
    }

    @PostMapping("/create")
    public CompletableFuture<String> create(@RequestBody CategoryRequestDTO r) {
        return commandGateway.send(new CreateCategoryCommand(
                UUID.randomUUID().toString(), r.name(), r.description()));
    }

    @PutMapping("/update/{id}")
    public CompletableFuture<String> update(@PathVariable String id,
                                            @RequestBody CategoryRequestDTO r) {
        return commandGateway.send(new UpdateCategoryCommand(id, r.name(), r.description()));
    }

    @DeleteMapping("/delete/{id}")
    public CompletableFuture<String> delete(@PathVariable String id) {
        return commandGateway.send(new DeleteCategoryCommand(id));
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<String> handleException(Exception e) {
        return ResponseEntity.internalServerError().body(e.getMessage());
    }
}