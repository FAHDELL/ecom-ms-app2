package net.fahd.inventory_service.repositories;

import net.fahd.inventory_service.entities.Products;
import org.springframework.data.jpa.repository.JpaRepository;

//@RepositoryRestResource(path = "products")
public interface ProductRepository extends JpaRepository<Products,Long> {
}
