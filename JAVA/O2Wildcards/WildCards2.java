package JAVA.O2Wildcards;

import java.util.ArrayList;
import java.util.List;

public class WildCards2 {

    static void main(String[] args) {

        List<Dog> dogList = new ArrayList<>();
        dogList.add(new Dog());
        dogList.add(new Dog());
        fun(dogList);

        List<Animal> animalList = new ArrayList<>();
        animalList.add(new Animal());
        animalList.add(new Animal());
        fun(animalList);

    }

    static void fun(List<? extends Animal> values){
        for (Animal animal1 : values){
            if (animal1 == null){
                continue;
            }
            animal1.eat();
//            animal1.walk();

        }
    }


}