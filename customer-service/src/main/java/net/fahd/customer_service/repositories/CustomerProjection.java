package net.fahd.customer_service.repositories;

import net.fahd.customer_service.entities.Customer;


//@Projection(name = "fullCustomer" , types = Customer.class)
public interface CustomerProjection {
    public Long getId();
    public String getName();
    public String getEmail();
}
