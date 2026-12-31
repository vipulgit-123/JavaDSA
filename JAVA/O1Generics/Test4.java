package JAVA.O1Generics;

public class Test4 {

    /*public static int getResult(int x){
        return x+5;
    }*/

/*    public static Object getResult(Object x){
        return x;
    }*/

    public static <T> T getResult(T x){
        return x;
    }

    public static <T,U> void printPair(T first, U second){
        System.out.println(first+" , "+second);
    }

    public static void main(String[] args) {

        //int y = getResult(5);
//        int y = (int) getResult("hello"); // give ClassCastException - runtime error
//        Integer y = (Integer) getResult("hello"); // give ClassCastException - runtime error
//        String y = (String) getResult("Hello");

        String y  = getResult("Hello");
        System.out.println(y);

        printPair(11,30); //type Inference



    }
}
