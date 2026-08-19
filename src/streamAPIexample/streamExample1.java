package streamAPIexample;

import java.util.ArrayList;
import java.util.List;

public class streamExample1 {


    public static class Employee {
        String salary;
        public Employee(String salary) {
            this.salary = salary;
        }
        public String getSalary() {
            return salary;
        }
        // object class toString() method Override
        @Override
        public String toString() {
            return salary;
        }
    }
    public static void main (String args[])
    {

        List<Employee> listEmp = new ArrayList<>();
        listEmp.add(new Employee("4000"));
        listEmp.add(new Employee("6000"));
        listEmp.add(new Employee("5000"));

        for(Employee e:listEmp)
        {
            //System.out.println(e.getSalary());
            System.out.println(e.toString());
        }
    int sum =
            listEmp.stream()
                .map(employee -> employee.salary)
                .map(Integer::parseInt)
                        .reduce(0,Integer::sum);
                //.reduce(0,(tmpSum, value)-> tmpSum+value);

                System.out.println("Result: "+sum);
    }
}
