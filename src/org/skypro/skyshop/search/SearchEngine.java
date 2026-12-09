package org.skypro.skyshop.search;

public class SearchEngine {
    private final Searchable[] searchables;
    private int count = 0;

    public SearchEngine(int capacity) {
        this.searchables = new Searchable[capacity];
    }

    public void add(Searchable searchable) {
        if (count == searchables.length) {
            return;
        }
        searchables[count] = searchable;
        count++;
    }

    public Searchable[] search(String query) {
        Searchable[] results = new Searchable[5];
        int resultCount = 0;
        for (Searchable searchable : searchables) {
            if (searchable != null && searchable.getSearchTerm().contains(query)) {
                results[resultCount] = searchable;
                resultCount++;
                if (resultCount == results.length) {
                    break;
                }
            }
        }
        return results;
    }

    public Searchable findBestMatch(String search) throws BestResultNotFound {
        Searchable best = null;
        int bestScore = 0;
        for (Searchable searchable : searchables) {
            if (searchable == null) {
                continue;
            }
            String term = searchable.getSearchTerm();
            int score = 0;
            int index = 0;
            int substringIndex = term.indexOf(search, index);
            while (substringIndex != -1) {
                score++;
                index = substringIndex + search.length();
                substringIndex = term.indexOf(search, index);
            }
            if (score > bestScore) {
                bestScore = score;
                best = searchable;
            }
        }
        if (best == null) {
            throw new BestResultNotFound("Для поискового запроса \"" + search + "\" не нашлось подходящего объекта");
        }
        return best;
    }
}