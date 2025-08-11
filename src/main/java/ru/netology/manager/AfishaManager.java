package ru.netology.manager;

import ru.netology.domain.Film;
import ru.netology.domain.PurchaseItem;
import ru.netology.repository.AfishaRepository;

public class AfishaManager {
    private AfishaRepository repository;

    public AfishaManager(AfishaRepository repository) {
        this.repository = repository;
    }

    public void add(Film film) {
        repository.save(film);
    }

    public Film[] findAll() {
        return repository.findAll();
    }

    public Film[] getAll() {
        Film[] films = repository.findAll();
        Film[] result = new Film[films.length];
        for (int i = 0; i < result.length; i++) {
            result[i] = films[films.length - i - 1];
        }
        return result;
    }

    public Film getById(int id) {
        return repository.findById(id);
    }

    public void deleteById(int id) {
        repository.removeById(id);
    }

    public void clearAll() {
        repository.removeAll();
    }


}
