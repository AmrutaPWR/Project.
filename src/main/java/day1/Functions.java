package day1;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Function;
import java.util.stream.Collectors;

public class Functions {

    public static void main(String[] args) {
//Convert a list of integers to a list of their squares.
        List<Integer> nums = List.of(1, 3, 4, 2, 14, 9);
        List<Integer> sqrs = nums.stream().map(n -> n * n).collect(Collectors.toCollection(ArrayList::new)); //java 8 - mutable collection of choice
        System.out.println(sqrs);
        Function<List<Integer>, List<Integer>> sqrFunc = list ->
                list.stream().map(n -> n * n).toList(); // toList java 16 immutable list , high performance.
        System.out.println(sqrFunc.apply(nums));


//Convert a list of strings to uppercase.

        List<String> names = List.of("ant", "elephant", "cat");
        Function<List<String>, List<String>> toUppercase = list -> list.stream().map(String::toUpperCase).toList();
        System.out.println(toUppercase.apply(names));

//Find the factorial of a number using Function.

        Function<Integer, Long> fact = n-> {
         long result =1;
          for (int i =1; i<=n ; i++){
              result *=i;
          }
          return result;
        };
        System.out.println(fact.apply(5));
//
//Extract domain name from an email ("amruta@gmail.com" → "gmail").
        Function<String, String> extractDomain = email -> {
            // Split at '@' to get domain part
            String domainPart = email.split("@")[1]; // "gmail.com"
            // Split at '.' to get main domain
            return domainPart.split("\\.")[0]; // "gmail"
        };

        String email = "amruta@gmail.com";
        String domain = extractDomain.apply(email);

        System.out.println("Domain: " + domain);
//
//Convert a LocalDate to its day of the week.
        Function<LocalDate, String> dayOfWeek = date -> date.getDayOfWeek().name();
        System.out.println(dayOfWeek.apply(LocalDate.now()));
//
//Function that trims a string and appends “!” at the end.
        Function<String, String> trimAppend = s -> s.trim() + "!";
        System.out.println(trimAppend.apply("  Hello  "));

//
//Function that converts temperature from Celsius to Fahrenheit.
        Function<Double, Double> celsiusToFahrenheit = celsius -> (celsius * 9 / 5) + 32;
        System.out.println(celsiusToFahrenheit.apply(30.0));

//Function that returns the sum of digits of an integer.
        Function<Integer, Integer> sumOfDigits = n -> {
            int sum = 0;
            while (n > 0) {
                sum += n % 10;
                n /= 10;
            }
            return sum;
        };
        System.out.println(sumOfDigits.apply(12345));
    }
}
