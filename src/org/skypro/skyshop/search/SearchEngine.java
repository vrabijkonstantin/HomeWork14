package org.skypro.skyshop.search;

import java.util.Map;
import java.util.TreeMap;

public class SearchEngine {
    private final Searchable[] searchables;
    private int size;

    public SearchEngine(int capacity) {
        searchables = new Searchable[capacity];
    }

    public void add(Searchable searchable) {
        if (size >= searchables.length) {
            throw new IllegalStateException("Поисковый движок заполнен, невозможно добавить объект: " + searchable);
        }
        searchables[size++] = searchable;
    }

    public Map<String, Searchable> search(String query) {
        Map<String, Searchable> results = new TreeMap<>();
        for (int i = 0; i < size; i++) {
            Searchable searchable = searchables[i];
            if (searchable.getSearchTerm().contains(query)) {
                results.put(searchable.getName(), searchable);
            }
        }
        return results;
    }

    public Searchable findBestMatch(String query) throws BestResultNotFound {
        Searchable bestMatch = null;
        int maxCount = 0;
        for (int i = 0; i < size; i++) {
            Searchable searchable = searchables[i];
            int count = countOccurrences(searchable.getSearchTerm(), query);
            if (count > maxCount) {
                bestMatch = searchable;
                maxCount = count;
            }
        }
        if (bestMatch == null) {
            throw new BestResultNotFound("Не найдено подходящего объекта для запроса \"" + query + "\"");
        }
        return bestMatch;
    }

    private int countOccurrences(String text, String query) {
        int count = 0;
        int index = 0;
        while ((index = text.indexOf(query, index)) != -1) {
            count++;
            index += query.length();
        }
        return count;
    }
}