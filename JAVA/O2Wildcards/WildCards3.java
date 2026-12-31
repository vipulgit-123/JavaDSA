package JAVA.O2Wildcards;

import java.util.ArrayList;
import java.util.List;

//generics with Lower Bound.

public class WildCards3 {

    static void main(String[] args) {

        List<Animal> animalList = new ArrayList<>();
        animalList.add(new Animal());
        animalList.add(new Animal());
        fun(animalList);

    }

    static void fun(List<? super Animal> values){
      //writing
        values.add(new Animal());
      values.add(new Dog());

      //Reading
        for(Object obj : values){
            Animal a = (Animal) obj;
            a.eat();
        }
    }


}