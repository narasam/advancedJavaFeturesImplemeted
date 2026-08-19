import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

class Studs implements Comparable<Studs>
{
    int age;
    String name;


    public Studs(int age, String name) {
        this.age = age;
        this.name = name;
    }

    public String toString() {
        return "Student [age=" + age + ", name=" + name +"]";
    }

    public int compareTo(Studs that) {
        if(this.age%10 > that.age%10)
            return 1;
        else
            return -1;
    }
}
// Same logic can also be implemeted using class which implements comparable interface as below
public class ComparableForExample2 {

    public static void main (String[] args) {

        List<Studs> studsObj = new ArrayList<>();
        studsObj.add(new Studs(12,"Nandita"));
        studsObj.add(new Studs(34,"Arnav"));
        studsObj.add(new Studs(78,"Chiuu"));
        studsObj.add(new Studs(52,"Sina"));
        studsObj.add(new Studs(33,"Piyuu"));

        studsObj.forEach(System.out::println);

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
       // Comparator<Stud> comp = (i, j) -> (i.age%10 > j.age%10)?1:-1;

        Collections.sort(studsObj);
        System.out.println(studsObj);

    }
}
