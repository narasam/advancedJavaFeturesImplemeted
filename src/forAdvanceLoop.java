import java.util.Arrays;
import java.util.List;

public class forAdvanceLoop {

    public static void main(String[] args) {

        List<Integer> li = Arrays.asList(8,3,6,9,2,4);

        /*for(int num : li)
        {
            System.out.println(num);
        }*/
        // foreach loop to print Collection Array List values
        li.forEach(System.out::println);
        // for each loop with method call
        li.forEach(forAdvanceLoop::doubleit);

        System.out.println(li.stream().map(i -> i*2).reduce(0, Integer::sum));

        // add all the elememts which are divisible by 5
        List<Integer> inputList = Arrays.asList(12,20,35,46,55,68,75);
        int result = 0;
        for (int number : inputList) {
           if(number % 5 == 0) result +=  number;
        }
        System.out.println("Result : "+result);

        // using STream API
        System.out.println(inputList.stream().filter(i -> i%5 == 0).map(i -> i*2).reduce(0, Integer::sum));
        // find first value after doubling it, only values which are divisible by 5
        System.out.println(inputList.stream().filter(i -> i%5 == 0).map(i -> i*2).findFirst());
        // if no values then it will print 0
        System.out.println(inputList.stream().filter(i -> i%5 == 0).map(i -> i*2).findFirst().orElse(0));
    }

    public static void doubleit(int i) {
        System.out.println(i*i);
    }
}
