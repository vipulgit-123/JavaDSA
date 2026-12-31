package JAVA.O4LambdasFunctionalInterface.FunctionalComposition;

import java.util.function.Function;

public class Demo {
    static void main(String[] args) {
        Function<Integer,Integer> equation = x->((x+2)*3);
        System.out.println(equation.apply(2));

        Function<Integer,Integer> add = x->x+2;  //f(x)
        Function<Integer,Integer> mul = x->x*3; //g(x)

        int ans  = mul.apply(add.apply(2)); //f(g(x));
        System.out.println(ans);

        int answer = add.andThen(mul).apply(2);
        System.out.println(answer);
    }
}
