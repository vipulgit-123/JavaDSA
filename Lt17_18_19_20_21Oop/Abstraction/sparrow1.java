package Lt17_18_19_20_21Oop.Abstraction;

public class sparrow1 implements BirdInterface {
    @Override
    public void fly() {
        System.out.println("Sparrow flying");
    }

    @Override
    public void eat() {
        System.out.println("Sparrow Eating");
    }

    @Override
    public void speak() {
        System.out.println("Sparrow Chirping");
    }
}
