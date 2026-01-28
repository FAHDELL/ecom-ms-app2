package net.fahd.order_service.web;

import lombok.AllArgsConstructor;
import net.fahd.order_service.entities.Order;
import net.fahd.order_service.model.Customer;
import net.fahd.order_service.model.Product;
import net.fahd.order_service.repositories.OrderRepository;
import net.fahd.order_service.repositories.ProductItemRepository;
import net.fahd.order_service.service.CustomerRestClientService;
import net.fahd.order_service.service.InventoryRestClientService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@AllArgsConstructor
public class OrderServiceRestController {

     private OrderRepository orderRepository;
     private ProductItemRepository productItemRepository;
     private CustomerRestClientService customerRestClientService;
     private InventoryRestClientService inventoryRestClientService;

     @GetMapping("/orders/{id}")
     public Order getOrderById(@PathVariable Long id) {

          Order order = orderRepository.findById(id).orElseThrow();

          Customer customer =
                  customerRestClientService.customerById(order.getCustomerId());

          order.setCustomer(customer);

          order.getProductItems().forEach(productItem -> {
               Product product =
                       inventoryRestClientService.productById(productItem.getProductId());
               productItem.setProduct(product);
          });

          return order;
     }

     @GetMapping("/orders")
     public List<Order> getAllOrders() {

          List<Order> orders = orderRepository.findAll();

          orders.forEach(order -> {

               Customer customer =
                       customerRestClientService.customerById(order.getCustomerId());
               order.setCustomer(customer);

               order.getProductItems().forEach(productItem -> {
                    Product product =
                            inventoryRestClientService.productById(productItem.getProductId());
                    productItem.setProduct(product);
               });
          });

          return orders;
     }

     @GetMapping("/by-customer/{customerId}")
     public List<Order> ordersByCustomer(@PathVariable Long customerId) {
          return orderRepository.findByCustomerId(customerId);
     }

}

