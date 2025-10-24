package day1;

import java.util.*;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;

public class FunctionalProgrammingDay1 {

    public static void main(String[] args) {

        System.out.println("=== ✅ Day 1: Functional Programming Basics ===\n");

        // 🔹 Task 1 – Lambda Expressions
        MyCheck isPositive = n -> n > 0;
        MyCheck isEven = n -> n % 2 == 0;

        System.out.println("isPositive(10): " + isPositive.check(10));
        System.out.println("isEven(7): " + isEven.check(7));

        BiOperation multiply = (a, b) -> a * b;
        System.out.println("multiply(3, 4): " + multiply.operate(3, 4));

        // 🔹 Task 2 – Predicate
        Predicate<String> startsWithA = s -> s.startsWith("A");
        Predicate<Integer> greaterThan10 = n -> n > 10;

        System.out.println("startsWithA(Amruta): " + startsWithA.test("Amruta"));
        System.out.println("greaterThan10(7): " + greaterThan10.test(7));

        // 🔹 Task 3 – Function
        Function<String, String> toUpperCase = s -> s.toUpperCase();
        Function<String, Integer> stringLength = s -> s.length();

        System.out.println("toUpperCase(java): " + toUpperCase.apply("java"));
        System.out.println("stringLength(Functional): " + stringLength.apply("Functional"));

        // 🔹 Task 4 – Consumer
        Consumer<Integer> printSquare = n -> System.out.println(n + " squared = " + (n * n));
        Consumer<String> printReversed = s -> System.out.println("Reversed of " + s + " = " + new StringBuilder(s).reverse());

        printSquare.accept(5);
        printReversed.accept("Amruta");

        // 🔹 Task 5 – Supplier
        Supplier<Integer> random1to100 = () -> new Random().nextInt(100) + 1;
        Supplier<Date> currentDate = Date::new;

        System.out.println("Random number: " + random1to100.get());
        System.out.println("Current date: " + currentDate.get());

        // 🔹 Step 4 – Mini Practice
        System.out.println("\n=== Mini Practice ===");
        Predicate<Integer> isPrime = n -> {
            if (n < 2) return false;
            for (int i = 2; i <= Math.sqrt(n); i++) {
                if (n % i == 0) return false;
            }
            return true;
        };
        System.out.println("isPrime(11): " + isPrime.test(11));

        Function<String, String> reverseString = s -> new StringBuilder(s).reverse().toString();
        System.out.println("reverseString(hello): " + reverseString.apply("hello"));

        Consumer<List<Integer>> printSquares = list -> list.forEach(num -> System.out.println(num + "² = " + (num * num)));
        printSquares.accept(Arrays.asList(1, 2, 3, 4, 5));

        Supplier<String> uuidGenerator = () -> UUID.randomUUID().toString();
        System.out.println("Generated UUID: " + uuidGenerator.get());
    }

    // Custom Functional Interfaces
    @FunctionalInterface
    interface MyCheck {
        boolean check(int n);
    }

    @FunctionalInterface
    interface BiOperation {
        int operate(int a, int b);
    }
}
