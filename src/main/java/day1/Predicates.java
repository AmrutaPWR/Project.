package day1;

import java.util.List;
import java.util.function.Predicate;

public class Predicates {

//

    public static void main(String[] args) {
//Check if a string contains only digits.
        Predicate<String> containsOnlyDigits = s ->{
            for (char c : s.toCharArray()) {
                if (!Character.isDigit(c)) {
                    return false;
                }
            }
            return true;
        };
        Predicate<String> isDigit = s->s.matches("\\d+");
        System.out.println("Check if a string contains only digits.");
        System.out.println(containsOnlyDigits.test("12345")); // true
        System.out.println(isDigit.test("12345")); // true
        System.out.println(containsOnlyDigits.test("12345a")); // false
        System.out.println(isDigit.test("aq12a45")); // false

        //Check if a list is empty.
        Predicate<List<String>> isEmpty = List::isEmpty;
        System.out.println("Check if a list is empty.");
        System.out.println(isEmpty.test(List.of("a", "Adnaj")));
        System.out.println(isEmpty.test(List.of()));

        //Check if a number is a perfect square.
        Predicate<Integer> perfectSqr = n->Math.sqrt(n) % 1 == 0;
        System.out.println("Check if a number is a perfect square.");
        System.out.println(perfectSqr.test(16)); // true
        System.out.println(perfectSqr.test(15)); // false

        //Check if an email is valid (contains “@” and ends with “.com”).
        Predicate<String> isValidEmail = s->s.contains("@") && s.endsWith(".com");
        System.out.println("Check if an email is valid (contains “@” and ends with “.com”).");
        System.out.println(isValidEmail.test("amruta@gmail.com")); // true
        System.out.println(isValidEmail.test("amruta@gmail")); // false

        //Combine two predicates — one checks if a number is even, another if it’s greater than 100.
        Predicate<Integer> isEven = n-> n%2 ==0;
        Predicate<Integer> greaterThan100 = n->n>100;
        System.out.println("Combine two predicates — one checks if a number is even, another if it’s greater than 100.");
        System.out.println(isEven.and(greaterThan100).test(102)); // true
        System.out.println(isEven.and(greaterThan100).test(98)); // false

        //Given a name, check if it starts and ends with the same letter.
        Predicate<String> name = s-> s.startsWith(s.substring(s.length()-1));
        Predicate<String> name2 = s-> s.charAt(0) == s.charAt(s.length()-1);
       System.out.println("Name starts and ends with same letter");
        System.out.println(name2.test("Amruta")); // false
        System.out.println(name.test("Amruta")); // false
        System.out.println(name2.test("AmrutaA")); // true
        System.out.println(name.test("AmrutaA")); // true
        System.out.println(name.test("AmrutaB")); // false

        //Predicate to check if a year is a leap year.
        Predicate<Integer> leapYear = n-> n%4 ==0;
        System.out.println("Check if a year is a leap year.");
        System.out.println(leapYear.test(2020)); // true
        System.out.println(leapYear.test(2021)); // false

        //Check if a word is a palindrome
        Predicate<String> palWord = s->{
            StringBuilder sb = new StringBuilder(s);
            return sb.reverse().toString().equals(s);
        };
        System.out.println("Check if a word is a palindrome");
        System.out.println(palWord.test("racecar")); // true
        System.out.println(palWord.test("hello")); // false
    }
}
