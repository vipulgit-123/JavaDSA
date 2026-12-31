package JAVA.O4LambdasFunctionalInterface.FunctionalInterface;

public class Demo {
    static void main(String[] args) {
        /*Calculator cal = new Addition();
        print(3,4,cal);*/
        //by using lambda function;

        print(5,4,(a,b)->(a+b));

    }

    static void print(int a, int b, Calculator c){
        System.out.println(c.calculate(a,b));
    }
}

@FunctionalInterface
interface Calculator{
    int calculate(int a , int b);
}

class Addition implements Calculator{
    @Override
    public int calculate(int a, int b){
        return a+b;
    }
}
