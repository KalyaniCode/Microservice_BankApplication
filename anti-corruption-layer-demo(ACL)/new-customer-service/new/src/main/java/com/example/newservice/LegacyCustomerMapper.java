
        package com.example.new;
        import org.springframework.stereotype.Component;
        import java.util.UUID;
        @Component public class LegacyCustomerMapper {
            public Customer toCustomer(LegacyCustomerDTO legacy) {
                Customer customer = new Customer();
                customer.setId(UUID.fromString(legacy.getCust_id()));
                customer.setFullName(legacy.getCust_name());
                customer.setAddress(legacy.getCust_address());
                return customer;
            }
        }
    