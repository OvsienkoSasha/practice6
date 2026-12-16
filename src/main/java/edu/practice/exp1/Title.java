package edu.practice.exp1;

import java.util.Objects;

public class Title {
    private final long id;
    private final String name;
    private final int year;

    public Title(long id, String name, int year) {
        this.id = id;
        this.name = name;
        this.year = year;
    }

    public long getId() { return id; }
    public String getName() { return name; }
    public int getYear() { return year; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Title)) return false;
        return id == ((Title) o).id;
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

    @Override
    public String toString() {
        return "Title{id=" + id + ", name='" + name + "', year=" + year + "}";
    }
}