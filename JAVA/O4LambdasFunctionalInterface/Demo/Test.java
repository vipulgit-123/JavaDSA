package JAVA.O4LambdasFunctionalInterface.Demo;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class Test {
    static void main(String[] args) {
        List<Student> list = new ArrayList<>();
        list.add(new Student(95,"Rohit",101));
        list.add(new Student(69,"Sohan",102));
        list.add(new Student(75,"Ram",103));
        list.add(new Student(85,"Shyam",104));
        list.add(new Student(45,"Sumit",105));

        Comparator<Student> c1 = new sortByMarks();
        Comparator<Student> c2 = new sortByName();
        Comparator<Student> c3 = new sortByRollNo();

        Collections.sort(list,c1);
//        Collections.sort(list,c2);
//        Collections.sort(list,c3);

        for (Student s : list){
            System.out.printf("%d, %s, %d%n", s.rollNo, s.name, s.marks);
        }
    }
}
