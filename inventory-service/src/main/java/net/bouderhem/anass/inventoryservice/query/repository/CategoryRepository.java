package net.bouderhem.anass.inventoryservice.query.repository;

import net.bouderhem.anass.inventoryservice.query.entities.Category;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CategoryRepository extends JpaRepository<Category, String> {
}