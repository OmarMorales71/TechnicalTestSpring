package com.omortega.TechnicalTest;


import java.io.BufferedInputStream;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.nio.file.NoSuchFileException;
import java.time.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.OptionalDouble;
import java.util.Set;
import java.util.Spliterator;
import java.util.TreeMap;
import java.util.TreeSet;
import java.util.function.Consumer;
import java.util.function.DoubleToIntFunction;
import java.util.function.ToIntFunction;
import java.util.jar.JarException;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import static java.util.Arrays.asList;
public class Main {
    public static final int has=4;


    final int age = 10;
    final int fishEaten;
    final static String name;

    { fishEaten = 10;
        double[] summerHours  = { 9, 21 };
    }

    static {
        name = LocalDate.now().toString();
    }

    public Main() {
        //name = "Robert";
    }

    static char a;
 double dance(Integer speed) {
            return switch (speed) {
                   case 5 -> {yield 4;}
                   case 10 -> 8;
                   case 15,20 -> 12;
                   default -> 20;
                   };
         }
     static public void walk1(Integer... steps) {
        // Not necessary, but shows steps is of type int[]
        System.out.print(steps.length);
    }

    void printOnlyIntegers(final int number) {
        int low = (int)Math.round(123.45);
        int[] f = {4,4};
    }
    public static void main(String[] args) {

        List<? super Integer> g = new ArrayList<Object>();
        g.add(4);
        System.out.println(g.get(0).getClass().getName());
    }
    public static void walk(int[] integers) {}


    public String label(String title, String author) {
        return """
           Book:
           """ + title + " by " + author;
    }
    public void prepare() {
        String labelled = label("""
      Java Study Guide
      For Java 21
      2024 Edition""", "Jeanne & Scott");
        System.out.println(labelled);
    }
}

class Falcon extends Main {
    //public final int has=4;
    public void fly(int numMiles) {
        System.out.println(has);
        walk1();
    }
    public void fly(short numFeet) {}
    public boolean fly() { return false; }
    void fly(int numMiles, short numFeet) {}
    public void fly(short numFeet, int numMiles) throws Exception {}
}

 interface Schedule {
    default void wakeUp()        { checkTime(7);  }
    private void haveBreakfast() { checkTime(9);  }
    static void workOut()        { checkTime(18); }
    private static void checkTime(int hour) {
        if (hour > 17) {
            System.out.println("You’re late!");
        } else {
            System.out.println("You have "+(17-hour)+" hours left "
                    + "to make the appointment");
        }
        var f = new ArrayList<>();

    }
}

enum Season{
    A,B,C,D
}

sealed class Frog  {}
 non-sealed   class GlassFrog extends Frog {}
non-sealed   class GlassFro2g extends Frog {}


abstract sealed class Fish permits Trout, Bass {}
final class Trout extends Fish {}
final class Bass extends Fish {}

class Main2{
    public static void main(String[] args) {

    }

}

 class Park {
     class Ride {
       private int price = 6;
    }

    public static void main(String[] args) {
               Ride ride = new Park().new Ride();
               System.out.println(ride.price);
         } }


class PrintNumbers {
     private int length = 5;
     public Object calculate() {
                final int width = 20;
                class Calculator {
           public void multiply() {
                              System.out.print(length * width);
                           }
        }
               var calculator = new Calculator();
               calculator.multiply();
               return calculator;
            }
    public static void main(String[] args) {
               var printer = new PrintNumbers();
                printer.calculate();  // 100
            }
 }

record Walrus(List<String> diet) {}
record Exhibit(Walrus animal, String location) {}

class A{

}

  class Ostrich {
    private int count;
     class OstrichWrangler {
       public int stampede() {
                      return count;
                   } } }

@FunctionalInterface
 interface Sleep {
     void snore() ;
    default int getZzz() { return 1; }
}

@FunctionalInterface
 interface Dive {
    String toString();
    public boolean equals(Object o);
    public abstract int hashCode();
    public void dive();
}
class Omar implements Dive {

    @Override
    public void dive() {
        var d = 1.0;
        ToIntFunction<Double> f1 = x -> 1;
        f1.applyAsInt(d);

    }
}

class Crow {
     private String color="";

    public void caw2(String name) {
        String volume = "loudly";
        //name = "Caty";
        color = "black2";

        Consumer<String> consumer = s ->
                System.out.println(name + " says "       // DOES NOT COMPILE
                        + volume + " that she is " + color);  // DOES NOT COMPILE
        //volume = "softly";
    }
     public void caw(String name) {
                String volume = "loudly";
                //name = "Caty";
                color = "black";

                Consumer<String> consumer = s ->
                          System.out.println(name + " says "       // DOES NOT COMPILE
                             + volume + " that she is " + color);  // DOES NOT COMPILE
               //volume = "softly";

            }
 }


interface Flyer { void fly(); }
class HangGlider implements Flyer { public void fly() {} }
class Goose implements Flyer { public void fly() {} }
class Omar2{
    void anyFlyer(List<Flyer> flyer) {}
    void groupOfFlyers(List<? extends Flyer> flyer) {}
    public static void main(String[] args) {
        Locale locale = Locale.getDefault();
        System.out.println(locale);
          // hi_IN

    }

    public static void addSound(List<? super String> list) {
        var one = Stream.of("Bonobo");
        var three = Stream.of(one, one, one);
        var two = Stream.of("Mama Gorilla", "Baby Gorilla");

        Stream.concat(Stream.concat(one, two), three)
                .forEach(System.out::println);
    }

    private static int count = 20;
    static public void incrementCountBadly() {
        var stream = List.of("bird-", "bunny-", "cat-", "dog-", "fish-", "lamb-",
                  "mouse-");
        Spliterator<String> originalBagOfFood = stream.spliterator();
    }
}







