package streamAPIexample;

import java.lang.reflect.Array;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class StreamExample5 {

    public static void main(String[] args) {

        Stream<String> list = Stream.of("Alice", "Bob", "Alpha", "Peter", "Jojn", "Peter");

        List<String> str = list
                .sorted()
                .map(String::toLowerCase)
                .distinct()
                .peek(System.out::println)
                .toList();

    }
}
