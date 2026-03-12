package org.example.store;

import java.util.ArrayList;

public class Store {

    ArrayList<Product> products = new ArrayList<>();
    double money = 0;

    public void add(Product p) {
        products.add(p);
    }

    public void sell(int id, int q) {

        for (Product p : products) {

            if (p.getId() == id) {

                if (p.getQuantity() >= q) {
                    p.decreaseQuantity(q);
                    money += p.getPrice() * q;
                    System.out.println("Продано");
                } else {
                    System.out.println("Нет товара");
                }

                return;
            }
        }

        System.out.println("Товар не найден");
    }

    public void show() {

        for (Product p : products) {
            p.displayProductInfo();
        }

    }

    public void money() {
        System.out.println("Доход: " + money);
    }
}