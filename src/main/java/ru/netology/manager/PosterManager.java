package ru.netology;

public class PosterManager {
    private int limit;
    private Film films[] = new Film[0];

    public PosterManager() {
        this.limit = 10;
    }

    public PosterManager(int limit) {
        this.limit = limit;
    }

    public void add(Film film) {
        int length = films.length + 1;
        Film[] tmp = new Film[length];
        for (int i = 0; i < films.length; i++) {
            tmp[i] = films[i];
        }
        tmp[tmp.length - 1] = film;
        // int lastIndex = tmp.length - 1;
        // tmp [lastIndex] = film;
        films = tmp;
    }

    public Film[] getAll() {
        Film[] result = new Film[films.length]; {
            for (int i = 0; i < result.length; i++) {
                int index = films.length - i - 1;
                result[i] = films[index];
            }
            return result;
        }
    }
}


