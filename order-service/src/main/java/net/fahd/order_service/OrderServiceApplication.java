package net.fahd.order_service;

import net.fahd.order_service.entities.Order;
import net.fahd.order_service.entities.ProductItem;
import net.fahd.order_service.enums.orderStatus;
import net.fahd.order_service.model.Customer;
import net.fahd.order_service.model.Product;
import net.fahd.order_service.repositories.OrderRepository;
import net.fahd.order_service.repositories.ProductItemRepository;
import net.fahd.order_service.service.CustomerRestClientService;
import net.fahd.order_service.service.InventoryRestClientService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.context.annotation.Bean;

import java.util.Collection;
import java.util.Date;
import java.util.List;
import java.util.Random;

@SpringBootApplication
@EnableFeignClients
public class OrderServiceApplication {

	public static void main(String[] args) {
		SpringApplication.run(OrderServiceApplication.class, args);
	}

	@Bean
	CommandLineRunner start(OrderRepository orderRepository ,
							ProductItemRepository productItemRepository,
							CustomerRestClientService customerRestClientService,
							InventoryRestClientService inventoryRestClientService) {
		return args -> {
			//List<Customer> customers = customerRestClientService.allCustomers().getContent().stream().toList();
			List<Customer> customers = customerRestClientService.allCustomers().stream().toList();
			//List<Product>  products = inventoryRestClientService.allProducts().getContent().stream().toList();
			List<Product>  products = inventoryRestClientService.allProducts().stream().toList();

			//Long customerId = 1L;
			Random random = new Random();
			//Customer customer = customerRestClientService.customerById(customerId);

			for(int i=0;i<20;i++){
				Order order = Order.builder()
						.customerId(customers.get(random.nextInt(customers.size())).getId())
						.Status(Math.random()>0.5? orderStatus.PENDING:orderStatus.CREATED)
						.createdAt(new Date())
						.build();
				Order saveOrder = orderRepository.save(order);

                for (Product product : products) {
                    ProductItem productItem = ProductItem.builder()
                            .order(saveOrder)
                            .productId(product.getId())
                            .price(product.getPrice())
                            .quantity(1 + random.nextInt(10))
                            .discount(Math.random())
                            .build();
					productItemRepository.save(productItem);
                }
			}

		};




	}

}
