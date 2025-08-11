package ru.netology.manager;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import ru.netology.domain.Film;
import ru.netology.domain.PurchaseItem;
import ru.netology.repository.AfishaRepository;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.doReturn;
import static org.mockito.Mockito.verify;


@ExtendWith(MockitoExtension.class)
public class AfishaManagerTest {

    @Mock
    private AfishaRepository repositoryAfisha;

    @InjectMocks
    private AfishaManager managerAfisha;
    private Film first = new Film(1, "Титаник");
    private Film second = new Film(2, "Интерстеллер");
    private Film third = new Film(3, "Матрица");

    @Test
    void shouldReturnAllFilms() {
        AfishaRepository repo = new AfishaRepository();
        Film film1 = new Film(1, "Титаник");
        Film film2 = new Film(2, "Матрица");

        repo.save(film1);
        repo.save(film2);

        Film[] expected = {film1, film2};
        Film[] actual = repo.findAll();

        assertArrayEquals(expected, actual);
    }

}
