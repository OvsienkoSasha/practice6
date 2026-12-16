package edu.practice.exp1;

import java.util.List;

public class Main {

    static <T> void printAll(List<T> list) {
        for (T item : list) {
            System.out.println(item);
        }
    }

    static double total(List<? extends Number> numbers) {
        double sum = 0;
        for (Number n : numbers) {
            sum += n.doubleValue();
        }
        return sum;
    }

    public static void main(String[] args) {
        Box<Title> box = new Box<>();
        box.put(new Title(1, "Дюна", 2021));

        System.out.println(box.get());

        printAll(List.of(new Title(2, "Аркейн", 2021), new Title(3, "Венздей", 2022)));

        List<Integer> ints = List.of(1, 2, 3);
        System.out.println(total(ints)); // помилка 2

        ObjectBox objBox = new ObjectBox();
        objBox.put("abc");
        Title t = (Title) objBox.get();
        System.out.println(t);
    }
}