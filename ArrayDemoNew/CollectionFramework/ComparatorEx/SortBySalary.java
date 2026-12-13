package ArrayDemoNew.CollectionFramework.ComparatorEx;

import java.util.Comparator;

public class SortBySalary implements Comparator<Employee> {
    public int compare(Employee e3, Employee e4){
        return e4.getSalary()- e3.getSalary();
    }
}
