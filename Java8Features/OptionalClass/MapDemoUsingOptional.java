package Java8Features.OptionalClass;
import java.util.Optional;

public class MapDemoUsingOptional {
    static void main(String[] args) {
        Optional<User> user = getUser();

//        if(user!=null){
//            Address add = user.address;
//            if(add != null) {
//                String city = add.city;
//                if(city!=null){
//                    System.out.println(city);           // this code check for null for every time so we can use Optional for this
//                }
//            }
//        }

        user.map(x->x.address)     // by using Optional class we have reduced the multiple null check and verbose code
                .map(y->y.city)
                .ifPresent(System.out::println);


    }
//    private static User getUser(){
    private static Optional<User> getUser(){
        Address add = new Address();
        add.city = "Nagpur";

        User user = new User();
        user.address = add;

        return Optional.of(user);
    }
}

class Address{
    public String city;
}

class User{
    public Address address;
}