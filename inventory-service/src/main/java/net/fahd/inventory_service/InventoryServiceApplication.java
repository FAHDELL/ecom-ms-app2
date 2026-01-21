package net.fahd.inventory_service;

import net.fahd.inventory_service.entities.Products;
import net.fahd.inventory_service.repositories.ProductRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.context.annotation.Bean;

import java.util.List;
import java.util.Random;

@SpringBootApplication
@EnableDiscoveryClient
public class InventoryServiceApplication {

	public static void main(String[] args) {
		SpringApplication.run(InventoryServiceApplication.class, args);
	}

	@Bean
	CommandLineRunner commandLineRunner(ProductRepository productRepository) {
		return args -> {

			Random rand = new Random();
			for (int i = 1; i <= 10; i++) {
				productRepository.saveAll(List.of(
						Products.builder()
								.name("Computer Science"+i)
								.qte(rand.nextInt(200))
								.price(1200+Math.random()*1000)
								.build()
				));
			}
		};
	}

}
