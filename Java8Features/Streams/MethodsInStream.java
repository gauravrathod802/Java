package Java8Features.Streams;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class MethodsInStream {
    public static void main(String[] args) {
        List<Integer> list =new ArrayList<>(List.of(1,12,45,11,13));

//        long num=list.stream()
//                .filter(x->x>10)
//                .count();
//        System.out.println(num);

        List<Integer> list2= list.stream()
                .map(x -> x + 2)
                .collect(Collectors.toList());
        System.out.println(list2);

        List<String> str=new ArrayList<>(List.of("AA","BBB","CCCC"));

        Map<Integer,String> map=str.stream()
                .collect(Collectors.toMap(
                        x->x.length(),
                        x->x
                ));

        System.out.println(map);

    }
}
