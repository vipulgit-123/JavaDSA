package Lt17_18_19_20_21Oop.Abstraction;

public class sparrow extends Bird {
    @Override
    void fly() {
        System.out.println("Sparrow flying");
    }

    @Override
    void eat() {
        System.out.println("Sparrow Eating");
    }

    @Override
    void speak() {
        System.out.println("Sparrow Chirping");
    }
}
