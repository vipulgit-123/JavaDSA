package JAVA.O1Generics;

public class Test5ForBound {

    public static void main(String[] args) {
        Boxer<Integer>b1  = new Boxer<>();
        b1.value =5;
        b1.printDouble();
    }
}

//Bound in generics
//UpperBound --> T is atleast Number or Its type

class Boxer<T extends Number>{
    T value;

    public void printDouble() {
        System.out.println(value.doubleValue());
    }
}
