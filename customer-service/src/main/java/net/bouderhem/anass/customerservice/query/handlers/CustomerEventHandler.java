package net.bouderhem.anass.customerservice.query.handlers;

import net.bouderhem.anass.customerservice.events.CustomerCreatedEvent;
import net.bouderhem.anass.customerservice.events.CustomerDeletedEvent;
import net.bouderhem.anass.customerservice.events.CustomerUpdatedEvent;
import net.bouderhem.anass.customerservice.query.entities.Customer;
import net.bouderhem.anass.customerservice.query.queries.GetAllCustomersQuery;
import net.bouderhem.anass.customerservice.query.queries.GetCustomerByIdQuery;
import net.bouderhem.anass.customerservice.query.repository.CustomerRepository;
import org.axonframework.eventhandling.EventHandler;
import org.axonframework.queryhandling.QueryHandler;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class CustomerEventHandler {
    private final CustomerRepository repository;

    public CustomerEventHandler(CustomerRepository repository) {
        this.repository = repository;
    }

    @EventHandler
    public void on(CustomerCreatedEvent e) {
        repository.save(new Customer(e.getCustomerId(), e.getName(),
                e.getAddress(), e.getEmail(), e.getPhone()));
    }

    @EventHandler
    public void on(CustomerUpdatedEvent e) {
        repository.findById(e.getCustomerId()).ifPresent(c -> {
            c.setName(e.getName());
            c.setAddress(e.getAddress());
            c.setEmail(e.getEmail());
            c.setPhone(e.getPhone());
            repository.save(c);
        });
    }

    @EventHandler
    public void on(CustomerDeletedEvent e) {
        repository.deleteById(e.getCustomerId());
    }

    @QueryHandler
    public List<Customer> handle(GetAllCustomersQuery query) {
        return repository.findAll();
    }

    @QueryHandler
    public Customer handle(GetCustomerByIdQuery query) {
        return repository.findById(query.getId())
                .orElseThrow(() -> new RuntimeException("Client non trouvé"));
    }
}
