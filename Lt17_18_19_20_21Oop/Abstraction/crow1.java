package Lt17_18_19_20_21Oop.Abstraction;

public class crow1 implements BirdInterface {
    @Override
    public void fly() {
        System.out.println("Crow flying");
    }

    @Override
    public void eat() {
        System.out.println("Crow Eating");
    }

    @Override
    public void speak() {
        System.out.println("Crow Chirping");
    }
}
