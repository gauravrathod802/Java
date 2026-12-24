package ArrayDemoNew.CollectionFramework.ComparatorEx;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;

public class ComparatorUsingLambda {
    static void main(String[] args) {

        ArrayList<Employee1> emp = new ArrayList<>();
        emp.add(new Employee1(101, "Gaurav"));
        emp.add(new Employee1(103, "Vikas"));
        emp.add(new Employee1(102, "Arnab"));
        emp.add(new Employee1(105, "Zebra"));

//        Collections.sort(emp, (e1, e2)-> e2.id - e1.id);
        Collections.sort(emp, (e1, e2)-> e2.name.compareTo(e1.name) );

        System.out.println(emp.toString());
    }
}

class Employee1{
    int id;
    String name;

    public Employee1(int id, String name){
        this.id = id;
        this.name = name;
    }
    @Override
    public String toString() {
        return this.id + " " + this.name;
    }
}
