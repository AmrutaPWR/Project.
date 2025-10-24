package day2Streams;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

import static java.util.Arrays.stream;

public class StreamsApi {
//
//Given a list of employees (custom objects), filter only those with salary > 50,000.
    public static void main(String[] args) {
        //Given a list of integers, return a list of squares of even numbers.
        List<Integer> numbers = List.of(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);
//        List<Integer> sqrs = numbers.stream().filter(n -> n % 2 == 0).map(n -> n * n).toList();
        List<Integer> sqrs = numbers.stream().filter(n -> n % 2 == 0).map(n -> n * n).collect(Collectors.toList());

        System.out.println(sqrs);

//      From a list of names, return only those with length > 4.
        List<String> names = List.of("amruta", "Krushba", "Samrtha", "om");
        List<String> nameResult = names.stream().filter(name -> name.length() > 4).toList();
        System.out.println(nameResult);

        //Count how many numbers are greater than 50.
        List<Integer> nums = List.of(1, 4, 122, -23, 5, 0, 23, 53, 61);
        long countNums = nums.stream().filter(n -> n > 50).count();
        System.out.println(countNums);

        //Find the maximum number in a list using reduce().
//        nums.stream().

        //From a list of words, create a new list containing their lengths.
        List<String> words = List.of("amruta", "Krushna", "Samrtha", "om");
        List<Integer> wordLength = words.stream().map(String::length).toList();
        System.out.println(wordLength);

        //Find the sum of odd numbers from a list.
        List<Integer> odds = List.of(1, 3, 2, 4, 5);
        int oddsum = odds.stream().filter(n -> n % 2 != 0).reduce(0, (a, b) -> a + b);
        System.out.println(oddsum);

        //Remove duplicates from a list of numbers.
        List<Integer> duplicates = List.of(1, 3, 2, 4, 2, 4, 5);
        List<Integer> removedDuplicates = duplicates.stream().distinct().toList();
        System.out.println(removedDuplicates);
//Given a sentence, split it into words and print only words starting with a vowel.
        String sentence = "This is a sentence with words starting with vowels";
        Arrays.stream(sentence.split(" "))
                .filter(word -> "aeiouAEIOU".contains(String.valueOf(word.charAt(0))))
                .forEach(System.out::println);

        //Sort a list of strings in reverse alphabetical order.
        List<String> sort = List.of("amruta", "krushna", "samrtha", "om");
        List<String> sorted = sort.stream().sorted((a,b)-> b.compareTo(a)).toList();
        System.out.println(sorted);
    }
}
