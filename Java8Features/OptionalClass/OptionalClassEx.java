package Java8Features.OptionalClass;
import java.util.Optional;

public class OptionalClassEx {
    public static void main(String[] args) {
        String name = null;    // This is bad design practise
        Optional<String> op = Optional.empty();    // this is a new approach to deal with null value we can explicitly define null value
        Optional<String> op2 = Optional.of("Gaurav");

        op.ifPresent(System.out::println);  //for op2 it will print Gaurav as o/p


        Optional<String> name2 = getName();
        //System.out.println(name2.get());    // this is a bad practise instead you can use isPresent

        if(name2.isPresent()){
            System.out.println(name2.get());  // it will not give any exception
        }

//        System.out.println(name2.orElse("It is having null value"));
//        System.out.println(name2.orElseGet(()-> "unknown"));
//        name2.ifPresentOrElse(System.out::println, ()->System.out.println("It is having null value"));
//        System.out.println(name2.orElseThrow());

       // optional using map
       Optional<String> name3 = Optional.of("Gaurav");

       name3.map(x->x.length())
               .filter(len -> len > 5)
               .ifPresent(System.out::println);

    }
    static Optional<String> getName(){
        return Optional.ofNullable(null);
    }

}

/*

1 .Optional class is wrapper to object to prevent from NullPointerException use it only when you're not sure that datatype or method
    will be not null
2 .It wraps the object on the top of it e.g. String
3. name.ifPresent() is a function in optional class to check whether string is null or not if the string is null then it will not print anything
    if present then it will print the value.
4. We can create an optional using Optional.of we cannot provide null using this
5. If we are not sure about the value will be null or not then you can use Optional.ofNullable
6. If we are using ofNullable(null) you cannot use get directly it will give NoSuchElementException you can use get with isPresent()
    you can use optional.empty then it will not print anything
7. You can use orElse if you are using ofNullable(null) to print something on screen
8. orElseGet uses supplier functional interface(which does not any i/p) we can provide some default similar to orElse. Only
    difference between them is if the value is preset then it will not even evaluate the supplier and orElse always evaluate other part
    if the value is present it will not print other part
9. orElseThrow will explicitly throw exception noSuchElementException
10. ifPresentOrElse(sout, ()->sout) takes a supplier as second parameter
11. The main difference between Optional and Stream is it works on single or no value/empty string/value object and stream
    work on multiple string/value object
12. Optional = mini Stream()
*/