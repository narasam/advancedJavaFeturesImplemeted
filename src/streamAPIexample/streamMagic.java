package streamAPIexample;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Stream;

public class streamMagic {


    public static void main(String[] args) {

        List<Integer> intlist = List.of(3,9,7);
        System.out.println("Print a Integer List of elements:");
        for(Integer num:intlist)
        {
            System.out.println(" "+num);
        }

        // create a sorted stream
        Stream<Integer> str = intlist.stream().sorted();
        //print the sorted stream
        str.forEach(System.out::println);
        // create sorted stream in descending order
        Stream<Integer> strDesc = intlist.stream().sorted((a,b)->b - a);
        strDesc.forEach(System.out::println);

        List<String> streamList = new ArrayList<>();
        streamList.add("Element 1");
        streamList.add("Element 2");
        streamList.add("Element 3");

        streamList.stream()
                .map(String::toLowerCase)
                .map(String::toUpperCase)
                .forEach(System.out::println);

        // add numbers in array
        System.out.println("Sum of the array numbers is : "+intlist.stream().reduce(0, (c,e) -> c+e));
        // multiply numbers in array
        System.out.println("Multiplication of the array numbers is : "+intlist.stream().reduce(1,(a,b) -> a*b));

    }
}
