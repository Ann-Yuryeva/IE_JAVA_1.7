package ru.netology.domain;

public class Film {
    private int id;
    private String name;
    private int length;

    public Film(int id, String name) {
        this.id = id;
        this.name = name;
    }

    public Film(String name) {
        this.name = name;
    }
    public String getName() {
        return name;
    }
    public int getId() { return id; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;

        Film film = (Film) o;

        if (id != film.id) return false;
        return name != null ? name.equals(film.name) : film.name == null;
    }

    @Override
    public int hashCode() {
        int result = id;
        result = 31 * result + (name != null ? name.hashCode() : 0);
        return result;
    }
}
