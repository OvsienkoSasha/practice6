package edu.practice.exp3;

public class TitleEqualsOnly {
    private final long id;

    public TitleEqualsOnly(long id) { this.id = id; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof TitleEqualsOnly)) return false;
        return id == ((TitleEqualsOnly) o).id;
    }
}