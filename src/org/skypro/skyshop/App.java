package org.skypro.skyshop;

import org.skypro.skyshop.basket.ProductBasket;
import org.skypro.skyshop.product.DiscountedProduct;
import org.skypro.skyshop.product.FixPriceProduct;
import org.skypro.skyshop.product.Product;
import org.skypro.skyshop.product.SimpleProduct;

public class App {
    public static void main(String[] args) {
        Product apple = new SimpleProduct("Яблоко", 60);
        Product bread = new SimpleProduct("Хлеб", 45);
        Product milk = new SimpleProduct("Молоко", 89);
        Product cheese = new DiscountedProduct("Сыр", 540, 20);
        Product coffee = new DiscountedProduct("Кофе", 699, 10);
        Product tea = new FixPriceProduct("Чай");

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