package JAVA.O2Wildcards;

import java.util.ArrayList;
import java.util.List;

public class WildCards {

    static void main(String[] args) {

        List<Animal> animalList = new ArrayList<>();
        animalList.add(new Animal());
        animalList.add(new Animal());
         fun(animalList);
        fun1(animalList);

        List<Dog> dogList = new ArrayList<>();
        dogList.add(new Dog());
        dogList.add(new Dog());
//        fun(dogList); //give compile time error
        fun1(dogList);

    }

    static void fun(List<Animal> animals){
        for (Animal animal1 : animals){

            if (animal1 == null){
                continue;
            }
            animal1.eat();
        }
    }
    static void fun1(List<?> values){
        for (Object obj : values){
            System.out.println(obj.getClass().getName());
        }

        Object object = values.get(0);
        System.out.println(object.getClass().getName());
    }

}