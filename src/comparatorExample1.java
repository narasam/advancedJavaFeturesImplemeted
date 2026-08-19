import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

class Student
{
    int age;
    String name;

}
public class comparatorExample1 {

    public static void main (String[] args) {

        List<Integer> num = new ArrayList<>();
        num.add(3);
        num.add(8);
        num.add(1);
        num.add(4);
        // bydefault sort has taken its own logic
        Collections.sort(num);
        num.forEach(System.out::println);

        // use comparator to sort on the basis of last digit of a number in array list
        Comparator<Integer> comp = new Comparator<Integer>() {

            public int compare(Integer i, Integer j) {
                if(i%10 > j%10)
                return 1;
                else
                return -1;
            }
        };

        List<Integer> numbers = new ArrayList<>();
        numbers.add(23);
        numbers.add(78);
        numbers.add(81);
        numbers.add(54);
        Collections.sort(numbers,comp);
        System.out.println(numbers);

    }
}
