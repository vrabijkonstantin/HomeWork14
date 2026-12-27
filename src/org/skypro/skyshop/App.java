package org.skypro.skyshop;

import org.skypro.skyshop.article.Article;
import org.skypro.skyshop.basket.ProductBasket;
import org.skypro.skyshop.product.DiscountedProduct;
import org.skypro.skyshop.product.FixPriceProduct;
import org.skypro.skyshop.product.Product;
import org.skypro.skyshop.product.SimpleProduct;
import org.skypro.skyshop.search.BestResultNotFound;
import org.skypro.skyshop.search.SearchEngine;
import org.skypro.skyshop.search.Searchable;

import java.util.Set;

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

        SearchEngine searchEngine = new SearchEngine();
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
        Set<Searchable> results = searchEngine.search("Молоко");
        for (Searchable searchable : results) {
            System.out.println(searchable.getStringRepresentation());
        }
        System.out.println();

        System.out.println("Поиск по слову 'чай':");
        Set<Searchable> teaResults = searchEngine.search("чай");
        for (Searchable searchable : teaResults) {
            System.out.println(searchable.getStringRepresentation());
        }
        System.out.println();

        System.out.println("Поиск по слову 'Сыр':");
        Set<Searchable> cheeseResults = searchEngine.search("Сыр");
        for (Searchable searchable : cheeseResults) {
            System.out.println(searchable.getStringRepresentation());
        }
        System.out.println();

        System.out.println("Поиск по слову 'Пельмени' (нет совпадений):");
        Set<Searchable> noResults = searchEngine.search("Пельмени");
        for (Searchable searchable : noResults) {
            System.out.println(searchable.getStringRepresentation());
        }
        System.out.println();

        System.out.println("Демонстрация проверок данных:");

        try {
            Product invalidName = new SimpleProduct("", 100);
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }

        try {
            Product blankName = new DiscountedProduct("   ", 500, 10);
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }

        try {
            Product zeroPrice = new SimpleProduct("Молоко", 0);
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }

        try {
            Product negativePrice = new SimpleProduct("Хлеб", -45);
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }

        try {
            Product negativeBasePrice = new DiscountedProduct("Сыр", -540, 20);
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }

        try {
            Product invalidDiscountLow = new DiscountedProduct("Кофе", 699, -10);
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }

        try {
            Product invalidDiscountHigh = new DiscountedProduct("Кофе", 699, 150);
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }

        System.out.println();
        System.out.println("Демонстрация поиска наиболее подходящего объекта:");

        try {
            Searchable bestMatch = searchEngine.findBestMatch("Молоко");
            System.out.println("Найден наиболее подходящий объект: " + bestMatch.getStringRepresentation());
        } catch (BestResultNotFound e) {
            System.out.println("Ошибка: " + e.getMessage());
        }

        try {
            Searchable bestMatch = searchEngine.findBestMatch("Пельмени");
            System.out.println("Найден наиболее подходящий объект: " + bestMatch.getStringRepresentation());
        } catch (BestResultNotFound e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
    }
}