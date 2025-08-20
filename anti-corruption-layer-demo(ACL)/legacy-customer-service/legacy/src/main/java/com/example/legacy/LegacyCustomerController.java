
package com.example.legacy;

import org.springframework.web.bind.annotation.*;
import java.util.UUID;

@RestController
@RequestMapping("/legacy/customers")
public class LegacyCustomerController {

    @GetMapping("/{id}")
    public LegacyCustomerDTO getCustomer(@PathVariable String id) {
        LegacyCustomerDTO customer = new LegacyCustomerDTO();
        customer.setCust_id(UUID.randomUUID().toString());
        customer.setCust_name("Legacy John Doe");
        customer.setCust_address("123 Legacy St, Oldtown");
        return customer;
    }
}
