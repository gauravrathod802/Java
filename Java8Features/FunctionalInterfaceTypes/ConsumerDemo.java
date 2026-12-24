package Java8Features.FunctionalInterfaceTypes;
import java.util.function.*;

public class ConsumerDemo {
    static void main(String[] args) {
        Consumer<String> name = System.out::println;
        Consumer<String> printUpperCase = s -> System.out.println(s.toUpperCase());

        Consumer<String> pipeline = name.andThen(printUpperCase);
        pipeline.accept("Gaurav");

    }
}
