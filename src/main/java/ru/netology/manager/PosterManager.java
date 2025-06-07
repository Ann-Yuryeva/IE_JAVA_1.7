package ru.netology.manager;

import ru.netology.domain.Film;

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
        films = tmp;
    }
//
//    public Film[] getLast() {
//        int resultLength = Math.min(films.length, limit);
//        Film[] result = new Film[resultLength];
//
//        for (int i = 0; i < resultLength; i++) {
//            result[i] = films[films.length - 1 - i];
//        }
//        return result;
//    }
//}

    public Film[] getLast() {
        int resultLength;
        if (films.length < limit) {
            resultLength = films.length;
        } else {
            resultLength = limit;
        }

        Film[] result = new Film[resultLength];
        for (int i = 0; i < resultLength; i++) {
            result[i] = films[films.length - 1 - i];
        }
        return result;
    }
}

