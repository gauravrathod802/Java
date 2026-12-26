package Java8Features.Streams;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public class TerminalOperationInStream {
    static void main(String[] args) {

        List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);

        List<Integer> list= numbers.stream()
                .filter(x -> x % 2 == 0)
                .collect(Collectors.toList());

        list.add(19);
        System.out.println(list);

//        list.add(19);      not allowed as this an immutable list
//                .forEach(System.out::println);

        Optional<Integer> sum = numbers.stream()
                .reduce((a,b) -> a + b);
        System.out.println(sum.get());

        int sum2 = numbers.stream()
                .reduce(0,(a,b)-> a + b);

        System.out.println(sum2);

        long count = list.stream()
                .filter(x -> x % 2 == 0)
                .count();

        System.out.println(count);

        Optional<Integer> findFirst = numbers.stream()
                .filter(x->x%2==0)
                .findFirst();

        System.out.println(findFirst.get());
    }
}


//Terminal operation
/*
1. We can have only one terminal operation in one stream instance we have to create another stream instance for another terminal operation
2. Adding multiple terminal operation will give us IllegalStateException
3. For consuming a stream we require a terminal operation without terminal operation the stream is called as Lazy stream/evaluation
4. Terminal operation:
   a . ForEach(System.out::println) it prints stream elements it uses consumer functional interface and accepts a value and
        prints. It does not return anything.It doesn't necessarily print. It performs whatever action you provide. e.g. sout(x*2);
   b . toList() it prints a list for this operation we require to provide a list reference to store stream elements into stream.
        it creates an immutable list which cannot be modified after consuming the stream we can also use set for this instead of list
   c . collect(Collectors.toList()) create mutable list in which elements can be added after stream is consumed
   d . reduce() it combines stream element into a single value for this we have to use optional<> class to store a value if we want to
        store a value into int then we have to provide an identity for this. Identity is a base value, if we are multiplying then we use 1
        as identity instead of 0
   e . count() it counts the number of element in a stream
   f . findFirst() it find the first element after intermediate operations are performed it takes optional
        findAny()	Returns any element	Optional<T>
        min()	Finds minimum element	Optional<T>
        max()	Finds maximum element	Optional<T>
        anyMatch()	Checks whether any element matches	boolean
        allMatch()	Checks whether all elements match	boolean
        noneMatch()	Checks whether no elements match	boolean

*/