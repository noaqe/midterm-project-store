package org.example.store;

import java.util.Scanner;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Store store = new Store();

        while (true) {
            System.out.println("\nМеню:");
            System.out.println("1. Добавить товар");
            System.out.println("2. Показать товары");
            System.out.println("3. Продать товар");
            System.out.println("4. Доход");
            System.out.println("5. Выход");
            System.out.print("Выбери: ");
            int option = scanner.nextInt();

            switch (option) {
                case 1:
                    System.out.print("ID товара: ");
                    int id = scanner.nextInt();
                    scanner.nextLine();

                    System.out.print("Название: ");
                    String name = scanner.nextLine();

                    System.out.print("Цена: ");
                    double price = scanner.nextDouble();

                    System.out.print("Количество: ");
                    int quantity = scanner.nextInt();

                    store.add(new Product(id, name, price, quantity));
                    break;

                case 2:
                    store.show();
                    break;

                case 3:
                    System.out.print("ID товара: ");
                    int sellId = scanner.nextInt();

                    System.out.print("Сколько продать: ");
                    int sellQuantity = scanner.nextInt();

                    store.sell(sellId, sellQuantity);
                    break;

                case 4:
                    store.money();
                    break;

                case 5:
                    System.out.println("Выход");
                    return;

                default:
                    System.out.println("Ошибка, выбери 1-5.");
            }
        }
    }
}