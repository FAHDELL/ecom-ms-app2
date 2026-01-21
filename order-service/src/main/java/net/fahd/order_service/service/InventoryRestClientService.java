package net.fahd.order_service.service;


import net.fahd.order_service.model.Product;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;

@FeignClient(name = "inventory-service")
public interface InventoryRestClientService {

    @GetMapping("/products/{id}")
    Product productById(@PathVariable("id") Long id); // Ajout de ("id") par sécurité

    @GetMapping("/products")
    List<Product> allProducts(); // CHANGEMENT : PagedModel -> List

}
