package JAVA.O4LambdasFunctionalInterface.FunctionalInterface;

import java.util.function.Supplier;

public class SupplierInter {

    static void main(String[] args) {
        Supplier<Double> supplier = ()->Math.random();

        System.out.println(supplier.get());
    }

}
