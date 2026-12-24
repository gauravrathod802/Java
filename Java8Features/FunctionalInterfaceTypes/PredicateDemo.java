package Java8Features.FunctionalInterfaceTypes;
import java.util.function.*;

public class PredicateDemo {
    static void main(String[] args) {
        Predicate<Integer> isGreater = x-> x> 35;
        Predicate<Integer> isEven = x-> x % 2 == 0;
        Predicate<Integer> isOdd = isEven.negate();

        System.out.println(isGreater.or(isEven).test(37));
        System.out.println(isGreater.and(isEven).test(37));
        System.out.println(isOdd.test(5));


    }
}
