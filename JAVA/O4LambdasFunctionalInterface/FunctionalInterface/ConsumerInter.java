package JAVA.O4LambdasFunctionalInterface.FunctionalInterface;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;

public class ConsumerInter {

    static void main(String[] args) {
        Consumer<Integer> print = x-> System.out.println(x);
        print.accept(5);

        List<Integer> list = new ArrayList<>(List.of(1,2,3,4,5,6,7,8,9,0));

        /*for (Integer i : list){
            System.out.println(i);
        }*/

        list.forEach(x-> System.out.print(x+", "));
    }
}
