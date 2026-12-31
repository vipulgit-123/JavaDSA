package JAVA.O5Streams.OptionalClass;

import java.util.Optional;

public class Demo {
    static void main(String[] args) {

        Optional<String> name = getName(); // receiving the value

        /*if (name.isPresent()){
            System.out.println( name.get());
        }*/

        //name.ifPresent(System.out::println);

        System.out.println(name.orElse("Unknown"));
//        System.out.println(name.orElseThrow());
        System.out.println(name.orElseGet(()->"Unknown"));
        name.ifPresentOrElse(System.out::println,()-> System.out.println("Unknown"));
    }
    
    static Optional<String> getName(){
//        return Optional.of("Vipul");
//        return Optional.empty();

//        return Optional.ofNullable("Vipul");
        return Optional.ofNullable(null);
    }


}
