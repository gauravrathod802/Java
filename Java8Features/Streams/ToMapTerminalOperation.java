package Java8Features.Streams;

import java.util.ArrayList;
import java.util.stream.*;
import java.util.*;

public class ToMapTerminalOperation {
    static void main(String[] args) {
        List<String> list = new ArrayList<>(List.of("aa", "bbb", "cc"));

        // here we have defined keys as the length of string and values as string value duplicate key will give exception
//        Map<Integer, String> map = list.stream()
//                .collect(Collectors.toMap(
//                        x -> x.length(),
//                        x-> x
//                ));
//        System.out.println(map);


//        groupBy is used to group the element based on a provided condition
        Map<Integer, List<String>> map1 = list.stream()
                .collect(Collectors.groupingBy(
                        x-> x.length()                      //here we have used similar length group
                ));
        System.out.println(map1);

    }
}

//flatMap flattens the multidimensional into one dimensional