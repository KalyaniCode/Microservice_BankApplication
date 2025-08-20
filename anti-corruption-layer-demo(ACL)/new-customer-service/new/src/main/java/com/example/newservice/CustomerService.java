
        package com.example.new;
        import org.springframework.stereotype.Service;
        @Service public class CustomerService {
            private final LegacyCustomerClient legacyClient;
            private final LegacyCustomerMapper mapper;
            public CustomerService(LegacyCustomerClient legacyClient, LegacyCustomerMapper mapper) {
                this.legacyClient = legacyClient;
                this.mapper = mapper;
            }
            public Customer getCustomer(String id) {
                LegacyCustomerDTO legacy = legacyClient.getLegacyCustomerById(id);
                return mapper.toCustomer(legacy);
            }
        }
    