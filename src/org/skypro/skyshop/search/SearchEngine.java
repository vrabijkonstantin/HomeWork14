package org.skypro.skyshop.search;

import java.util.HashSet;
import java.util.Set;
import java.util.TreeSet;
import java.util.stream.Collectors;

public class SearchEngine {
    private final Set<Searchable> searchables = new HashSet<>();

    public void add(Searchable searchable) {
        searchables.add(searchable);
    }

    public Set<Searchable> search(String query) {
        return searchables.stream()
                .filter(searchable -> searchable.getSearchTerm().contains(query))
                .collect(Collectors.toCollection(() -> new TreeSet<>((s1, s2) -> {
                    int cmp = Integer.compare(s2.getName().length(), s1.getName().length());
                    if (cmp == 0) {
                        return s1.getName().compareTo(s2.getName());
                    }
                    return cmp;
                })));
    }

    public Searchable findBestMatch(String query) throws BestResultNotFound {
        Searchable bestMatch = null;
        int maxCount = 0;
        for (Searchable searchable : searchables) {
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