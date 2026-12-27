package Java8Features.Streams;
import java.util.*;

public class ParallelStream {
    static void main(String[] args) {
        List<Integer> numbers = new ArrayList<>(List.of(1,2,4,19,3,55,5,9));

//        Sequential Stream
        numbers.stream()
                .map(x->x*2)
                .forEach(System.out::println);

        System.out.println("Parallel Stream start without any ordered output as it is running parallelly order is not guaranteed");
        numbers.parallelStream()
                .map(x->x*2)
                .forEach(System.out::println);

        numbers.parallelStream()
                .map(x->x*2)
                .forEachOrdered(System.out::println);

    }
}

/*
1. map,filter is a stateless operation it works on whole list one-by-one without waiting other element
2. sorted, distinct is a stateful operation which requires whole list it cannot sort one-by-one as it requires whole list for sorting
    Parallel stream executes parallelly so order is not guaranteed some thread might be waiting for resources some thread might be
    context switching and so on.
3. For guaranteed order there is method in parallelStream called forEachOrdered() but it waits for all element so it disadvantages
    the feature of parallelism and there is an overhead on forEach method
4. Split Iterator traverse the element, it decomposes/splits the source into parts. It has two method tryAdvance() and trySplit()
    tryAdvance is used for traversal and trySplit used for trying the splitting the source into parts it may or may not do
5. When parallel streams can help?:
    a . When the dataset is very huge
    b . When CPU intensive work is required
    c , If you are doing only stateless operation as we do not have to wait for other thread/elements
    d . Optimized data structure for parallel stream like Arrays, ArrayList

6. When not to use parallel stream:
    a . When dataset is small
    b . When there are lots of stateful operation
 */