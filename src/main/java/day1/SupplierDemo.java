package day1;

import java.util.function.Supplier;

public class SupplierDemo {
    public static void main(String[] args) {
        Supplier<Double> randomValue = () -> Math.random();
        System.out.println(randomValue.get());

//        ✅ Task 5:
//
//Supplier to generate random number between 1–100
//
//Supplier to return current date/time

        Supplier<Integer> random = ()->(int)(Math.random()*100);
        System.out.println(random.get());

        Supplier<String> dateTime = ()->java.time.LocalDateTime.now().toString();
        System.out.println(dateTime.get());
    }
}
