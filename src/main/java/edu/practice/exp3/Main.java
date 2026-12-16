package edu.practice.exp3;

import java.util.HashSet;
import java.util.Set;

public class Main {
    public static void main(String[] args) {
        Set<TitlePlain> plain = new HashSet<>();
        plain.add(new TitlePlain(1));
        plain.add(new TitlePlain(1));
        System.out.println("без equals і hashCode: size = " + plain.size()
                + ", contains = " + plain.contains(new TitlePlain(1)));

        Set<TitleEqualsOnly> equalsOnly = new HashSet<>();
        equalsOnly.add(new TitleEqualsOnly(1));
        equalsOnly.add(new TitleEqualsOnly(1));
        System.out.println("лише equals: size = " + equalsOnly.size()
                + ", contains = " + equalsOnly.contains(new TitleEqualsOnly(1)));

        Set<TitleFull> full = new HashSet<>();
        TitleFull first = new TitleFull(1);
        full.add(first);
        full.add(new TitleFull(1));
        System.out.println("equals і hashCode: size = " + full.size()
                + ", contains = " + full.contains(new TitleFull(1)));

        first.setId(2);
        System.out.println("після зміни id:");
        System.out.println("  contains(той самий об'єкт) = " + full.contains(first));
        System.out.println("  contains(id=1) = " + full.contains(new TitleFull(1)));
        System.out.println("  contains(id=2) = " + full.contains(new TitleFull(2)));
        System.out.println("  size = " + full.size());
    }
}