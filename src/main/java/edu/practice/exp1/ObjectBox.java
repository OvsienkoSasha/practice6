package edu.practice.exp1;

public class ObjectBox {
    private Object value;

    public void put(Object value) { this.value = value; }

    public Object get() { return value; }
}