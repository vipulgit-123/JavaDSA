package Lt17_18_19_20_21Oop;

import Lt17_18_19_20_21Oop.Encapsulation.Student;

public class Constructor {

    public static void main(String[] args) {

        Student s1 = new Student(1,15,"Rohan");
        System.out.println(s1.age);
        System.out.println(s1.id);
        System.out.println(s1.name);
        s1.Bunk();
        s1.sleep();
        s1.Study();


        Student s2 = new Student(s1);
        System.out.println(s2.id);
        System.out.println(s2.age);
        System.out.println(s2.name);

    }
}
