package net.bouderhem.anass.customerservice.query.controllers;

import net.bouderhem.anass.customerservice.query.entities.Customer;
import net.bouderhem.anass.customerservice.query.queries.GetAllCustomersQuery;
import net.bouderhem.anass.customerservice.query.queries.GetCustomerByIdQuery;
import org.axonframework.messaging.responsetypes.ResponseTypes;
import org.axonframework.queryhandling.QueryGateway;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.concurrent.CompletableFuture;

@RestController
@RequestMapping("/query")
public class CustomerQueryController {

    private final QueryGateway queryGateway;

    public CustomerQueryController(QueryGateway queryGateway) {
        this.queryGateway = queryGateway;
    }

    @GetMapping("/customers")
    public CompletableFuture<List<Customer>> all() {
        return queryGateway.query(new GetAllCustomersQuery(null),
                ResponseTypes.multipleInstancesOf(Customer.class));
    }

    @GetMapping("/customers/{id}")
    public CompletableFuture<Customer> byId(@PathVariable String id) {
        return queryGateway.query(new GetCustomerByIdQuery(id),
                ResponseTypes.instanceOf(Customer.class));
    }
}