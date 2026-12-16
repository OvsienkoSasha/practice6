package edu.practice.exp3;

public class TitleFull {
    private long id;

    public TitleFull(long id) { this.id = id; }

    public void setId(long id) { this.id = id; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof TitleFull)) return false;
        return id == ((TitleFull) o).id;
    }

    @Override
    public int hashCode() {
        return Long.hashCode(id);
    }
}