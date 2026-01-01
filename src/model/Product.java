package model;

public class Product {
    String name;
    Integer price;
    Integer quantityAvailable;

    public Product(String name, Integer price, Integer quantityAvailable)
    {
        this.name = name;
        this.price = price;
        this.quantityAvailable = quantityAvailable;
    }
}
