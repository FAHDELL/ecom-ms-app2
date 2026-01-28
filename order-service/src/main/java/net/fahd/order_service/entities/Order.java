package net.fahd.order_service.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import net.fahd.order_service.enums.orderStatus;
import net.fahd.order_service.model.Customer;

import java.util.Date;
import java.util.List;

@Entity
@Table(name = "orders")
@Data @NoArgsConstructor
@AllArgsConstructor @Builder
public class Order {

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private Date createdAt;
    private orderStatus Status;
    private Long customerId;
    @Transient
    private Customer customer;
    @OneToMany(mappedBy = "order")
    private List<ProductItem> ProductItems;

    public double getTotal(){
        double total = 0;
        for(ProductItem productItem : ProductItems){
            total += productItem.getAmount();
        }
        return total;
    }
}
