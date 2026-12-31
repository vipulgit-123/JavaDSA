package JAVA.O4LambdasFunctionalInterface.FunctionalInterface;

import java.util.function.Function;

public class FunctionInter {

    static void main(String[] args) {
        Function<Integer,Integer> square = x->x*x;

        System.out.println(square.apply(5));
    }
}
