package Lt17_18_19_20_21Oop.Abstraction;

public class crow extends Bird {
    @Override
    void fly() {
        System.out.println("Crow flying");
    }

    @Override
    void eat() {
        System.out.println("Crow Eating");
    }

    @Override
    void speak() {
        System.out.println("Crow Chirping");
    }
}
