package JAVA.O4LambdasFunctionalInterface.Demo;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Test1 {
    static void main(String[] args) {
        List<Student1> list = new ArrayList<>();
        list.add(new Student1(95,"Rohit",101));
        list.add(new Student1(69,"Sohan",102));
        list.add(new Student1(75,"Ram",103));
        list.add(new Student1(85,"Shyam",104));
        list.add(new Student1(45,"Sumit",105));

        //tightly coupled
        Collections.sort(list);
        for (Student1 s : list){
            System.out.printf("%d, %s, %d%n", s.rollNo, s.name, s.marks);
        }
    }
}
