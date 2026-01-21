package net.fahd.customer_service;

import net.fahd.customer_service.entities.Customer;
import net.fahd.customer_service.repositories.CustomerRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.util.List;

@SpringBootApplication
public class CustomerServiceApplication {

	public static void main(String[] args) {
		SpringApplication.run(CustomerServiceApplication.class, args);
	}

	@Bean
	CommandLineRunner commandLineRunner(CustomerRepository customerRepository) {
		return args -> {
			//Customer customer = new Customer();
			customerRepository.saveAll(List.of(
					Customer.builder()
							.name("Fahd")
							.email("fahd@gamil.com")
							.build(),
					Customer.builder()
							.name("Ahmed")
							.email("ahmed@gamil.com")
							.build(),
					Customer.builder()
							.name("Imane")
							.email("imane@gamil.com")
							.build()
			));

			customerRepository.findAll().forEach(System.out::println);

		};
	}

}
