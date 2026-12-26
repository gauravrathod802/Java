package Java8Features.FunctionalInterfaceTypes;

import java.util.function.*;

//Types of functional Interface
// 1. function
// 2. predicate
// 3. consumer
// 4. Supplier

public class FunctionInterface {
    static void main(String[] args) {

        //It has one input type and one return type, output apply method to perform action based on it. It transforms a value(first parameter is i/p and second o/p)
        Function<Integer, Integer> func = x-> x*x;
        System.out.println(func.apply(4));

        //It returns the boolean(true or false based on the condition takes T type). It tests a value with one input
        Predicate<Integer>  pred = x->(x%2==0);
        System.out.println(pred.test(4));

        //It internally accepts the input without using its accept method.  It consumes a value and does not return any value
        Consumer<Integer> con = x -> System.out.println(x);
        con.accept(10);

        //It supplies something.  It supplies a value with no input
        Supplier<Double> randomValue = () -> Math.random();
        System.out.println(randomValue.get());



    }
}
