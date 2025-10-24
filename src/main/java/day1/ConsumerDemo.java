package day1;

import java.util.function.Consumer;

public class ConsumerDemo {
    public static void main(String[] args) {
        Consumer<String> printer = s -> System.out.println("Hello " + s);
        printer.accept("Amruta");

//        ✅ Task 4:
//
//Consumer to print numbers squared
//
//Consumer to print string reversed

        Consumer<Integer> integerSqr = no->System.out.println(no*no);
        integerSqr.accept(5);

        Consumer<String> reversed = s->{
        	StringBuilder sb = new StringBuilder(s);
        	sb.reverse();
        	System.out.println(sb);
        };
        reversed.accept("Hello");

    }
}
