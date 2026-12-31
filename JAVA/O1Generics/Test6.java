package JAVA.O1Generics;

public class Test6 {
    public static void main(String[] args) {
        Zoo<Lion> b1 = new Zoo<>();
        Aqua<Fish> b2 = new Aqua<>();

//        b1.value.display();
//        b2.value.swim();
    }
}
class Zoo<T extends Animals>{
    T value;
}
class Aqua<T extends Animals & Swimmable>{
    T value;
}

class Animals{
    void display(){
        System.out.println("Displaying Animals");
    }
}

class Lion extends Animals{
    void display(){
        System.out.println("Displaying Lion");
    }

    void Roar(){
        System.out.println("Lion is Roaring");
    }
}

class Fish extends Animals implements Swimmable {
    @Override
    public void swim() {
        System.out.println("Fish is swimming");
    }
}

interface Swimmable{
    void swim();
}
