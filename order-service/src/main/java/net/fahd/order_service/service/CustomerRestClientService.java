package net.fahd.order_service.service;

import net.fahd.order_service.model.Customer;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;

@FeignClient(name = "customer-service")

public interface CustomerRestClientService {

    /* Methode de rest */
//    @GetMapping("/customers/{id}?projection=fullCustomer")
//    public Customer customerById(@PathVariable Long id);
//
//    @GetMapping("/customers?projection=fullCustomer")
    //public PagedModel<Customer> allCustomers();

    @GetMapping("/customers/{id}")
    public Customer customerById(@PathVariable("id") Long id);

    @GetMapping("/customers")
    public List<Customer> allCustomers(); // Remplacer PagedModel par List ou Collection

}
