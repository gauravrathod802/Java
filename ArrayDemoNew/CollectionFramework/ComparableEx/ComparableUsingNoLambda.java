package ArrayDemoNew.CollectionFramework.ComparableEx;

import java.util.ArrayList;
import java.util.Collections;

public class ComparableUsingNoLambda {
    public static void main(String[] args) {
        ArrayList<Employee> list = new ArrayList<>();
        list.add(new Employee(123,"Gaurav"));
        list.add(new Employee(122,"David"));
        list.add(new Employee(111, "anuj"));
        list.add(new Employee(101, "Kishan"));

        Collections.sort(list);
        System.out.println(list);
    }
}
class Employee implements Comparable<Employee> {
    int id;
    String name;

    public Employee(int id, String name){
        this.id = id;
        this.name = name;
    }

    @Override
    public int compareTo(Employee o) {
        return this.id-o.id;
    }

    public String toString(){
        return this.name + " " + this.id;
    }
}