package net.bouderhem.anass.customerservice.events;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class CustomerDeletedEvent {
    private String customerId;
}
