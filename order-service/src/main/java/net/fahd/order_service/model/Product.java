package net.fahd.order_service.model;

import lombok.Data;

@Data
public class Product {
    private Long id;
    private String name;
    private int qte;
    private double price;
}
