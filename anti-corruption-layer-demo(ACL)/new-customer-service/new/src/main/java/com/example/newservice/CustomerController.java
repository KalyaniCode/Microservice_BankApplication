
        package com.example.new;
        import org.springframework.web.bind.annotation.*;
        @RestController @RequestMapping("/customers")
        public class CustomerController {
            private final CustomerService customerService;
            public CustomerController(CustomerService customerService) {
                this.customerService = customerService;
            }
            @GetMapping("/{id}")
            public Customer getCustomer(@PathVariable String id) {
                return customerService.getCustomer(id);
            }
        }
    