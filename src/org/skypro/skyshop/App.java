package org.skypro.skyshop;

import org.skypro.skyshop.basket.ProductBasket;
import org.skypro.skyshop.product.Product;

public class App {
    public static void main(String[] args) {
        Product apple = new Product("Яблоко", 60);
        Product bread = new Product("Хлеб", 45);
        Product milk = new Product("Молоко", 89);
        Product cheese = new Product("Сыр", 540);
        Product coffee = new Product("Кофе", 699);
        Product tea = new Product("Чай", 320);

        ProductBasket basket = new ProductBasket();
        basket.addProduct(apple);
        basket.addProduct(bread);
        basket.addProduct(milk);
        basket.addProduct(cheese);
        basket.addProduct(coffee);

        basket.addProduct(tea);

        basket.printBasket();

        System.out.println("Общая стоимость: " + basket.getTotalPrice());
        System.out.println();

        System.out.println("Есть ли в корзине 'Молоко'? - " + basket.containsProduct("Молоко"));

        System.out.println("Есть ли в корзине 'Ананас'? - " + basket.containsProduct("Ананас"));
        System.out.println();

        basket.clearBasket();

        basket.printBasket();

        System.out.println("Общая стоимость: " + basket.getTotalPrice());

        System.out.println("Есть ли в корзине 'Молоко'? - " + basket.containsProduct("Молоко"));
    }
}
