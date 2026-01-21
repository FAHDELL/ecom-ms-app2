package net.fahd.customer_service.repositories;

import net.fahd.customer_service.entities.Customer;
import org.springframework.data.jpa.repository.JpaRepository;


//@RepositoryRestResource
public interface CustomerRepository extends JpaRepository<Customer,Long> {
}
