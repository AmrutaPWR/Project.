package day1;

import java.util.function.Consumer;
import java.util.function.Function;

public class FunctionDemo {
    public static void main(String[] args) {
        Function<Integer, Integer> square = n -> n * n;
        System.out.println(square.apply(5)); // 25


//        ✅ Task 3:
//
//Function to convert string to uppercase
//
//Function to calculate string length
        Function<String, String> upperCase = String::toUpperCase;
        System.out.println(upperCase.apply("hello")); // HELLO
        Function<String, Integer> length = String::length;
        System.out.println(length.apply("hello")); // 5

    }

}



