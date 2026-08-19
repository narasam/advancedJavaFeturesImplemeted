package streamAPIexample;

import java.io.IOException;
import java.lang.reflect.Array;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import java.util.stream.Stream;

public class streamExample2 {

    public static void main(String args[]) throws IOException {

        // 1 integer stream
        System.out.println("1 integer stream");
        System.out.println();
        IntStream
                .range(1,10)
                .forEach(System.out::print);
    System.out.println("2 Integer stream with skip");
        System.out.println();
        // 2 Integer stream with skip
    IntStream
            .range(1,9)
            .skip(5)
            .forEach(System.out::println);
        System.out.println();


        // 3 stream with sum
        System.out.println(
        IntStream
            .range(1,9)
            .sum());
        System.out.println();

        // 4 Stream.of, sorted and findFirst
        Stream.of("Ava","Arnav","Aneri","Albert","Eve")
                .sorted()
                .findFirst()
                .ifPresent(System.out::println);
        System.out.println();

        // 5 Stream from Array, sort, filter and print
        String[] names = {"Ava","eve","Albert","AShri"};

        Arrays.stream(names)
                .filter(x->x.startsWith("A"))
                .sorted()
                .forEach(System.out::println);

        // 6 Average of square int array
        Arrays.stream(new int[] {6,2,9,4,8,7})
                .map(x->x*x)
                .average()
                .ifPresent(System.out::println);

    // 7 Streams from List, filter and print
        List<String> people = Arrays.asList("Ai","Ankit","Brent","Arnav","Avik");

        people.stream()
                .map(String::toLowerCase)
                .filter(x->x.startsWith("a"))
                .forEach(System.out::println);

        // 8 stream rows from text file, sort, print
        Stream<String> input = Files.lines(Paths.get("src/streamAPIexample/data.txt"));

        input
                .sorted()
                .filter(x->x.length()>13)
                .forEach(System.out::println);
        input.close();

        // 9 stream with collection to list
        List<String> input2 = Files.lines(Paths.get("src/streamAPIexample/data.txt"))
                .sorted()
                .filter(x->x.length()>13)
                        .toList();
        input2.forEach(System.out::println);

        // 10 stream rows from csv file, parse the data from row
        Stream<String> rows = Files.lines(Paths.get("src/streamAPIexample/dataArray.txt"));
        rows.map(x->x.split(","))
                .filter(x->x.length == 4)
                .filter(x->Integer.parseInt(x[1])>15)
                .forEach(x->System.out.println(x[1] + " " +x[2] +" " +x[3]));

    }
}
