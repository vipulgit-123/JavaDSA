package JAVA.O1Generics;

public class Test {

    public static void main(String[] args) {

        Box2<Integer> b1 = new Box2<>(10);
        Box2<String> b2 = new Box2<>("Hello");
        Box2<Boolean> b3 = new Box2<>(true);

        System.out.println(b1.getValue() +5);
        System.out.println(b2.getValue()+5);
        System.out.println(b3.getValue());

    }
}
