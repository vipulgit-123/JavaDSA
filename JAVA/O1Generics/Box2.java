package JAVA.O1Generics;

public class Box2 <T>{//type parameter.
    private T value;

    public Box2(T value) {
        this.value = value;
    }

    public T getValue() {
        return value;
    }

    public void setValue(T value) {
        this.value = value;
    }
}
