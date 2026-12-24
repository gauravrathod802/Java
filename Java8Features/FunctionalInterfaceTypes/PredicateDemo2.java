package Java8Features.FunctionalInterfaceTypes;
import java.util.function.*;


public class PredicateDemo2 {
    static void main(String[] args) {
        Predicate<Student> isPassed = s -> s.marks >= 35;
        Predicate<Student> isAdult = s-> s.age > 18;

        Predicate<Student> isElligible = isPassed.and(isAdult);


        System.out.println(isElligible.test(new Student(36,19)));

    }
}

class Student{
    int marks;
    int age;

    Student(int marks, int age){
        this.marks = marks;
        this.age = age;
    }
}
