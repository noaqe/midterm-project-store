package org.example.store;

public class Product {
    private int id;
    private String name;
    private double price;
    private int quantity;

    public Product(int id, String name, double price, int quantity) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.quantity = quantity;
    }


    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }


    public void increaseQuantity(int quantity) {
        this.quantity += quantity;
    }


    public void decreaseQuantity(int quantity) {
        if (this.quantity >= quantity) {
            this.quantity -= quantity;
        } else {
            System.out.println("нехватка продуктов");
        }
    }


    public void displayProductInfo() {
        System.out.println("ID: " + id + ", название: " + name + ", цена: " + price + ", количество: " + quantity);
    }
}