package ru.netology.repository;

import org.junit.Test;
import ru.netology.domain.Film;
import ru.netology.manager.PosterManager;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;

public class AfishaRepositoryTest {

    @Test
    public void CheckSaveAndFindAll() {
        AfishaRepository afishaRepository = new AfishaRepository();

        Film film1 = new Film(1,"Матрица");
        Film film2 = new Film(2,"Титаник");
        Film film3 = new Film(3,"Аватар");

        afishaRepository.save(film1);
        afishaRepository.save(film2);

        Film[] expected = {film1, film2};
        Film[] actual = afishaRepository.findAll();
        assertArrayEquals(expected, actual);
    }

    @Test
    public void CheckFindById() {
        AfishaRepository repo = new AfishaRepository();
        Film film1 = new Film("Итерстеллер");
        repo.save(film1);

        assertEquals(film1, repo.findById(1));
        assertNull(repo.findById(999));
    }

    @Test
    public void CheckRemoveById() {
        AfishaRepository repo = new AfishaRepository();
        Film film1 = new Film(1,"Матрица");
        Film film2 = new Film(2,"Титаник");
        repo.save(film1);
        repo.save(film2);

        repo.removeById(1);
        Film[] expected = {film2};
        assertArrayEquals(expected, repo.findAll());
    }

    @Test
    public void shouldThrowIfIdNotExists() {
        AfishaRepository repo = new AfishaRepository();
        try {
            repo.removeById(1);
            fail("Ожидалось исключение, которое не было выброшено");
        } catch (IllegalArgumentException e) {
            //test passed
        }
        }

    @Test
    public void CheckExceptionIfIdNotFound() {
        AfishaRepository repo = new AfishaRepository();
        repo.save(new Film("Титаник"));

        assertThrows(IllegalArgumentException.class, () -> {
            repo.removeById(999);
        });
    }

    @Test
    public void checkRemoveAll() {
        AfishaRepository repo = new AfishaRepository();
        repo.save(new Film("Титаник"));
        repo.removeAll();

        assertEquals(0, repo.findAll().length);
    }
}