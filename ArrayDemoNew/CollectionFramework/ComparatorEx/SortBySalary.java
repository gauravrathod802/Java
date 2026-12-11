package ArrayDemoNew.CollectionFramework.ComparatorEx;

import java.util.Comparator;

public class SortBySalary implements Comparator<Employee> {
    public int compare(Employee e3, Employee e4){
        return e3.getSalary()- e4.getSalary();
    }
}
