package ru.netology.manager;

import org.junit.Test;
import ru.netology.domain.Film;

import static org.junit.jupiter.api.Assertions.*;

public class PosterManagerTest {

    Film film1 = new Film("Матрица");
    Film film2 = new Film("Титаник");
    Film film3 = new Film("Аватар");

    @Test
    public void shouldRemoveIfExists() {
        PosterManager manager = new PosterManager();
        int idToRemove = 4;
        manager.add(film1);
        manager.add(film2);
        manager.add(film3);

        Film[] expected = {film3, film2, film1};
        assertArrayEquals(expected, manager.getLast());
    }

    @Test
    public void shouldReturnAllIfLessThanLimit() {
        PosterManager manager = new PosterManager();
        manager.add(film1);
        manager.add(film2);
        manager.add(film3);

        Film[] expected1 = {film3, film2, film1};
        assertArrayEquals(expected1, manager.getLast());
    }

    @Test
    public void shouldRespectLimit() {
        PosterManager manager = new PosterManager(2);
        manager.add(film1);
        manager.add(film2);
        manager.add(film3);

        Film[] expected3 = {film3, film2};
        assertArrayEquals(expected3, manager.getLast());
    }

    @Test
    public void shouldReturnEmptyIfNothingAdded() {
        PosterManager manager = new PosterManager();
        Film[] expected4 = {};
        assertArrayEquals(expected4, manager.getLast());
    }
}