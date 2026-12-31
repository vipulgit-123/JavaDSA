package JAVA.O4LambdasFunctionalInterface.ConsumerChaning;

import java.util.function.Consumer;

public class Demo {

    static void main(String[] args) {
        Consumer<String> printName = System.out::println;
        Consumer<String> printUpperCase = x-> System.out.println(x.toUpperCase());

        Consumer<String> pipeline = printName.andThen(printUpperCase);
        pipeline.accept("Aditya");
    }
}
