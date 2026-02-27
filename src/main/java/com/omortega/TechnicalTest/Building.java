package com.omortega.TechnicalTest;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.TreeSet;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

class Al{}
class B extends Al{}
class Building {
    public static void main(String[] args) throws IOException {
        int g = 1;
        g = g++;
        System.out.println(g);
        TreeSet<Object> set = new TreeSet<>();
        set.add(-3);
        set.add(-334);

    }}


interface Fun {
    static int timing = 20;
    int dance();
}
abstract class Dance {
    static int timing = 10;
    abstract int dance();
}
 final class Swing extends Dance implements Fun {
    public int dance() { return 596; }
    public static void main(String[] args) {
        System.out.print(new Swing().dance());
    } }

