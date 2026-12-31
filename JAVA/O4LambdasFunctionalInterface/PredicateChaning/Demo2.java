package JAVA.O4LambdasFunctionalInterface.PredicateChaning;

import java.util.function.Predicate;

public class Demo2 {
    static void main(String[] args) {
        Predicate<Student> passed = student -> student.marks>= 40;
        Predicate<Student> isAdult = student -> student.age>= 18;

        Predicate<Student> isEligible = passed.and(isAdult);
        System.out.println(isEligible.test(new Student(17,47)));
        System.out.println(isEligible.test(new Student(19,37)));
        System.out.println(isEligible.test(new Student(29,87)));
    }
}


class Student{
    int marks;
    int age;

    public Student(int age, int marks) {
        this.age = age;
        this.marks = marks;
    }
}
