package net.fahd.inventory_service.entities;


//@Projection(name = "fullProduct" , types = {Products.class})
public interface ProductProjection {
    public Long getId();
    public  String getName();
    public double getPrice();
    public String getQte();

}
