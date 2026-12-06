package net.bouderhem.anass.inventoryservice.query.repository;

import net.bouderhem.anass.inventoryservice.query.entities.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product,String> {
}
