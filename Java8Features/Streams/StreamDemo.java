package Java8Features.Streams;
import java.util.*;

public class StreamDemo {
    static void main(String[] args) {
        List<Integer> num = new ArrayList(List.of(1, 2, 3, 4, 5, 6, 7, 8, 9));

//      filter uses a predicate based on that it check whether a condition is true or false

//        here num is a list which is acting as a source for the stream
        num.stream()
                .filter(x->x>1)         //here filter is an intermediate operation for stream
                .filter(x->x%2==0)
                .forEach(System.out::println); // here forEach is a terminal operation for stream


        System.out.println("Printing the second highest number");
        num.stream()
                .distinct()
                .sorted()
                .forEach(System.out::println);
    }
}
