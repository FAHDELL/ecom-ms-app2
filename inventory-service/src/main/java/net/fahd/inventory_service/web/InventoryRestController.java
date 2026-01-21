package net.fahd.inventory_service.web;

import lombok.AllArgsConstructor;
import net.fahd.inventory_service.entities.Products;
import net.fahd.inventory_service.repositories.ProductRepository;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@AllArgsConstructor
public class InventoryRestController {


    private ProductRepository productRepository;

    @GetMapping("/products/{id}")
    public Products getProductById(@PathVariable Long id){
        return productRepository.findById(id).get();
    }

    @GetMapping("/products")
    public List<Products> getProductById(){
        return productRepository.findAll();
    }
}
