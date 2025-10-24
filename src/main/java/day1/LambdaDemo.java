package day1;

import java.util.function.BinaryOperator;
import java.util.function.Predicate;
import java.util.function.Supplier;

public class LambdaDemo {

//    https://chatgpt.com/c/68ece1e5-5838-8321-b3f9-486bce225cd3


    public static void main(String[] args) {
        // Lambda to check even number
        MyCheck isEven = n -> n % 2 == 0;

        System.out.println(isEven.check(10)); // true
        System.out.println(isEven.check(7));  // false

//    Write lambdas for:
//
//    Check if number is positive
//
//    Check if string length > 5
//
//    Multiply 2 numbers
        MyCheck isPositive = n -> n > 0;
        Predicate<String> length = s -> s.length() > 5;
        BinaryOperator<Integer> multiply = (a, b) -> a * b;
        System.out.println(multiply.apply(3, 4)); // 12
        System.out.println(length.test("Hello")); // true
        System.out.println(length.test("Hi")); // false
        System.out.println(isPositive.check(5)); // true
        System.out.println(isPositive.check(-5)); // false

        //    ✅ Task 2:
        //
        //Predicate to check: string starts with “A”
        //
        //Predicate to check: number is > 10
        Predicate<String> startsWithA = s -> s.startsWith("A");
        Predicate<Integer> num = n -> n > 10;

        System.out.println(startsWithA.test("Apple")); // true
        System.out.println(startsWithA.test("Banana")); // false
        System.out.println(num.test(15)); // true
        System.out.println(num.test(5)); // false
    }

    interface MyCheck {
        boolean check(int n);
    }


}

