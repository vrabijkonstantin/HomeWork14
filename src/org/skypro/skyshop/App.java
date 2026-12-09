package org.skypro.skyshop;

import org.skypro.skyshop.article.Article;
import org.skypro.skyshop.basket.ProductBasket;
import org.skypro.skyshop.product.DiscountedProduct;
import org.skypro.skyshop.product.FixPriceProduct;
import org.skypro.skyshop.product.Product;
import org.skypro.skyshop.product.SimpleProduct;
import org.skypro.skyshop.search.SearchEngine;
import org.skypro.skyshop.search.Searchable;

import java.util.Arrays;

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
        System.out.println();

        SearchEngine searchEngine = new SearchEngine(10);
        searchEngine.add(apple);
        searchEngine.add(bread);
        searchEngine.add(milk);
        searchEngine.add(cheese);
        searchEngine.add(coffee);
        searchEngine.add(tea);

        Article milkArticle = new Article("Молоко и его польза", "Молоко является источником кальция и витаминов.");
        Article teaArticle = new Article("Чай: виды и способы заваривания", "Чай бывает черный, зеленый, белый и травяной.");
        Article cheeseArticle = new Article("Как выбрать сыр", "Сыр стоит выбирать по его виду и сроку выдержки.");

        searchEngine.add(milkArticle);
        searchEngine.add(teaArticle);
        searchEngine.add(cheeseArticle);

        System.out.println("Поиск по слову 'Молоко':");
        Searchable[] results = searchEngine.search("Молоко");
        System.out.println(Arrays.toString(results));
        System.out.println();

        System.out.println("Поиск по слову 'чай':");
        Searchable[] teaResults = searchEngine.search("чай");
        System.out.println(Arrays.toString(teaResults));
        System.out.println();

        System.out.println("Поиск по слову 'Сыр':");
        Searchable[] cheeseResults = searchEngine.search("Сыр");
        System.out.println(Arrays.toString(cheeseResults));
        System.out.println();

        System.out.println("Поиск по слову 'Пельмени' (нет совпадений):");
        Searchable[] noResults = searchEngine.search("Пельмени");
        System.out.println(Arrays.toString(noResults));
    }
}