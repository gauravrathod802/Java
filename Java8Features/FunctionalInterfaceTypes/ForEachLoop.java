package Java8Features.FunctionalInterfaceTypes;

import java.util.ArrayList;
import java.util.List;


public class ForEachLoop {
    static void main() {

        List<Integer> list = new ArrayList<>(List.of(1,3,4,5,6,7,8,9));

//        forEach uses consumer functional interface
        list.forEach((x)-> System.out.print(x+" "));
    }
}
