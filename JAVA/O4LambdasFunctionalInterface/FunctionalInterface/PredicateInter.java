package JAVA.O4LambdasFunctionalInterface.FunctionalInterface;

import java.util.function.Predicate;

public class PredicateInter {
    static void main(String[] args) {
        Predicate <Integer> isEven = x->x%2 ==0;
        System.out.println(isEven.test(8));
    }
}
