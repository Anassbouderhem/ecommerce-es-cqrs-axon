package net.bouderhem.anass.inventoryservice.commands.dtos;

public record ProductRequestDTO(String name, double price, int quantity, String categoryId) {
}
