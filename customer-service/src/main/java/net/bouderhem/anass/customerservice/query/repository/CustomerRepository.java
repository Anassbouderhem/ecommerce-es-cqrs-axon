package net.bouderhem.anass.customerservice.query.repository;

import net.bouderhem.anass.customerservice.query.entities.Customer;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CustomerRepository extends JpaRepository<Customer,String> {
}
