import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

class Stud
{
    int age;
    String name;

    public Stud(int age, String name) {
        this.age = age;
        this.name = name;
    }

    public String toString() {
        return "Student [age=" + age + ", name=" + name +"]";
    }
}
// Same logic can also be implemeted using class which implements comparable interface as below
public class comparatorExample2 {

    public static void main (String[] args) {

        List<Stud> studs = new ArrayList<>();
        studs.add(new Stud(12,"Nandita"));
        studs.add(new Stud(34,"Arnav"));
        studs.add(new Stud(78,"Chiuu"));
        studs.add(new Stud(52,"Sina"));
        studs.add(new Stud(33,"Piyuu"));

        studs.forEach(System.out::println);

        // use comparator to sort on the basis of last digit of a number in array list
        /*Comparator<Stud> comp = new Comparator<Stud>() {

            public int compare(Stud i, Stud j) {
                if(i.age%10 > j.age%10)
                    return 1;
                else
                    return -1;
            }
        };*/
        // lembda expression
        Comparator<Stud> comp = (i,  j) -> (i.age%10 > j.age%10)?1:-1;

        Collections.sort(studs,comp);
        System.out.println(studs);

    }
}
