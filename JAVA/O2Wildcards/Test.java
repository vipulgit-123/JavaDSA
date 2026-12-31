package JAVA.O2Wildcards;

import java.util.ArrayList;
import java.util.List;

public class Test {
    public static void main(String[] args) {
        // invariants in Generics

        Animal animal = new Dog();
        animal.eat();
        animal.walk();

        List<Dog> dogList = new ArrayList<>();
//        List<Animal> animals = dogList;// we can't do this

        Dog [] dogs = new Dog[10];
        Animal[] animals = dogs;

        animals[0] = new Dog();
        animals[1] = new Dog();
        animals[2] = new Dog();
        animals[3] = new Dog();
//        animals[4]  =  new Animal();

        for (Animal animal1 : animals){

            if (animal1 == null){
                continue;
            }

            animal1.eat();

        }
    }
}



