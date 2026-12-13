package ArrayDemoNew.CollectionFramework.ComparatorEx;

import java.util.ArrayList;
import java.util.Collections;

public class Main {
    public static void main(String[] args) {
        ArrayList<Employee> arr=new ArrayList<>();
        arr.add(new Employee("Gaurav", 24, 46000));
        arr.add(new Employee("Vikas", 35,10000));
        arr.add(new Employee("binod", 23, 70000));
        arr.add(new Employee("Bhushan", 25, 50000));

//        Collections.sort(arr, new SortByAge());

        ArrayList<Employee> arr2=new ArrayList<>(arr);

//        Collections.sort(arr2, new SortBySalary());

        arr2.sort(new SortBySalary());

        Collections.sort(arr, (m1, m2) ->
                Integer.compare(m1.getAge(), m2.getAge())
        );

        for(Employee e: arr){
            System.out.println(e.getName()+" "+ e.getAge()+" "+e.getSalary());
        }

        System.out.println("Sort by salary in descending order: ");
        for(Employee e: arr2){
            System.out.println(e.getName()+" "+ e.getAge()+" "+e.getSalary());
        }
    }
}
