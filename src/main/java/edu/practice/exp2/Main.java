package edu.practice.exp2;

import edu.practice.exp1.Title;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

public class Main {
    private static final int SIZE = 100_000;
    private static final int OPS = 1_000;
    private static final int RUNS = 5;

    public static void main(String[] args) {
        List<Title> source = new ArrayList<>(SIZE);
        for (int i = 0; i < SIZE; i++) {
            source.add(new Title(i, "Title " + i, 1990 + i % 35));
        }

        for (int run = 1; run <= RUNS; run++) {
            List<Title> arrayList = new ArrayList<>(source);
            List<Title> linkedList = new LinkedList<>(source);
            HashSet<Title> hashSet = new HashSet<>(source);

            System.out.println("Запуск " + run);
            System.out.printf("  ArrayList  contains: %.2f мс%n", measureContains(arrayList));
            System.out.printf("  LinkedList contains: %.2f мс%n", measureContains(linkedList));
            System.out.printf("  HashSet    contains: %.2f мс%n", measureContains(hashSet));
            System.out.printf("  ArrayList  insert:   %.2f мс%n", measureInsert(arrayList));
            System.out.printf("  LinkedList insert:   %.2f мс%n", measureInsert(linkedList));
        }

        removeDemo();
    }

    static double measureInsert(List<Title> list) {
        Title extra = new Title(-1, "New", 2026);
        long t0 = System.nanoTime();
        for (int i = 0; i < OPS; i++) {
            list.add(list.size() / 2, extra);
        }
        return (System.nanoTime() - t0) / 1_000_000.0;
    }

    static double measureContains(Collection<Title> collection) {
        int found = 0;
        long t0 = System.nanoTime();
        for (int i = 0; i < OPS; i++) {
            if (collection.contains(new Title(i * (SIZE / OPS), "", 0))) {
                found++;
            }
        }
        double ms = (System.nanoTime() - t0) / 1_000_000.0;
        if (found != OPS) throw new IllegalStateException("found = " + found);
        return ms;
    }

    static List<Title> sample() {
        List<Title> titles = new ArrayList<>();
        for (int i = 1; i <= 6; i++) {
            titles.add(new Title(i, "Title " + i, 2017 + i));
        }
        return titles;
    }

    static void removeDemo() {
        List<Title> titles = sample();
        try {
            for (Title t : titles) {
                if (t.getYear() < 2021) {
                    titles.remove(t);
                }
            }
        } catch (RuntimeException e) {
            e.printStackTrace(System.out);
        }
        System.out.println("Після for-each: " + titles.size() + " елементів");

        titles = sample();
        Iterator<Title> it = titles.iterator();
        while (it.hasNext()) {
            if (it.next().getYear() < 2021) {
                it.remove();
            }
        }
        System.out.println("Після Iterator: " + titles.size() + " елементів");
        for (Title t : titles) {
            System.out.println("  " + t);
        }
    }
}