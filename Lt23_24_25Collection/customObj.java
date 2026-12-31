package Lt23_24_25Collection;

import java.util.HashSet;

public class customObj {

    public static void main(String[] args) {

        HashSet<Student> set = new HashSet<>();

        Student s1 = new Student(1,"Vipul");
        Student s2 = new Student(1,"Vipul");
        Student s3 = new Student(1,"Vipul");

        set.add(s1);
        set.add(s2);
        set.add(s3);

        System.out.println(set);


    }
}
