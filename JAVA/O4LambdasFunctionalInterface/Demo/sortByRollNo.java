package JAVA.O4LambdasFunctionalInterface.Demo;

import java.util.Comparator;

public class sortByRollNo implements Comparator<Student> {
    @Override
    public int compare(Student o1, Student o2) {
        return o1.rollNo - o2.rollNo;
    }
}
