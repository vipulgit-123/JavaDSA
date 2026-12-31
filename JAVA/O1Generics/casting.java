package JAVA.O1Generics;

public class casting {
    public static void main(String[] args) {
/*        Animal a = new Dog();
        Dog d = new Dog();
//            upcasting
             a =d;

        a.eat();
        a.run();
        a.walk();
        d.barks();

        //downcasting
        ((Dog) a).barks();
        */

        //Upcasting
        String s  = "Hello";
        Object obj = s;
        System.out.println(obj);

        //Downcasting
        Object obj1 = "Vipul";
        String s1 = (String) obj1;

        System.out.println(s1);

        Object obj2 = 10;
        String s3 = (String) obj2;
        System.out.println(s3);
    }
}
