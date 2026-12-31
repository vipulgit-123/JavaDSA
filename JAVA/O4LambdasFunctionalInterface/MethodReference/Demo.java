package JAVA.O4LambdasFunctionalInterface.MethodReference;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;

public class Demo {
    static void main(String[] args) {
        Consumer<Integer> print = System.out::println;  //lambda function by using the Method reference
        print.accept(5);

        List<Integer> list = new ArrayList<>(List.of(1,2,3,4,5,6,7,8,9,0));
        list.forEach(System.out::println); //lambda function by using the Method reference


    }
}
