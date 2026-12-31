package JAVA.O1Generics;

public class Test2 {

    public static void main(String[] args) {

        Box b1 = new Box(10);
        Box b2 = new Box("Hello");
        Box b3 = new Box(true);

        //DownCasting -- riskyy
        //(because of Object class which is too Generic we can't perform any action directly )

        Integer x = (Integer) b1.getValues();
        String y = (String) b2.getValues();
        Boolean z = (Boolean) b3.getValues();

        System.out.println(x+5);
        System.out.println(y+5);
        System.out.println(z);

    }
}
