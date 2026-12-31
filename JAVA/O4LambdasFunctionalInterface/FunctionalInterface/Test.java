
package JAVA.O4LambdasFunctionalInterface.FunctionalInterface;


import java.util.ArrayList;
import java.util.Collections;

import java.util.List;

public class Test {
    static void main(String[] args) {
        List<Student> list = new ArrayList<>();
        list.add(new Student(95,"Rohit",101));
        list.add(new Student(69,"Sohan",102));
        list.add(new Student(75,"Ram",103));
        list.add(new Student(85,"Shyam",104));
        list.add(new Student(45,"Sumit",105));


        Collections.sort(list,(s1,s2) -> s1.marks - s2.marks);
//        Collections.sort(list,(s1,s2) -> s1.name.compareTo(s2.name));

        for (Student s : list){
            System.out.printf("%d, %s, %d%n", s.rollNo, s.name, s.marks);
        }
    }
}
