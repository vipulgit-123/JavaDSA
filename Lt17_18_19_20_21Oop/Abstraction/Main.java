package Lt17_18_19_20_21Oop.Abstraction;

public class Main {

    public static void doBirdStuff(Bird bird){
        bird.eat();
        bird.fly();
        bird.speak();
    }

    public static void doBirdStuff(BirdInterface bird){
        bird.eat();
        bird.fly();
        bird.speak();
    }

    public static void main(String[] args) {
       /*
        Bird bird = new sparrow();
        bird.eat();
        bird.fly();
        bird.speak();
        */

        doBirdStuff(new crow());
        doBirdStuff(new sparrow());

        doBirdStuff(new crow1());
        doBirdStuff(new sparrow1());

    }
}
