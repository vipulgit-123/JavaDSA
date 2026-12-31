package JAVA.O4LambdasFunctionalInterface.Demo;

public class Student1 implements Comparable<Student1>{

    String name;
    int rollNo;
    int marks;

    public Student1(int marks, String name, int rollNo) {
        this.marks = marks;
        this.name = name;
        this.rollNo = rollNo;
    }

    @Override
    public int compareTo(Student1 student) {
        return this.marks - student.marks;
    }
}
