package streamAPIexample;

import java.util.stream.IntStream;
import java.util.stream.Stream;

public class streamExample4 {

    public static void main(String args[]) {

        IntStream streamStr = "145678_Nandita".chars();
        //streamStr.forEach(System.out::println);
        streamStr.forEach(p -> System.out.println(p));

        Stream<String> streamInput = Stream.of("A$B$C$D".split("\\$"));
        streamInput.forEach(p -> System.out.println(p));

        Stream<String> streamInput2 = Stream.of("A$B$C$D".toLowerCase());
        streamInput2.forEach(p -> System.out.println(p));

        Stream<String> streamInput3 = Stream.of("A$B$C$D".replace('B','X'));
        streamInput3.forEach(p -> System.out.println(p));
    }
}
