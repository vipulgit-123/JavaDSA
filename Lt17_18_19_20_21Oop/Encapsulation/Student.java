package Lt17_18_19_20_21Oop.Encapsulation;

public class Student {
    public  int age;
    public  int id;
    public  String name;

    //parameterized constructor
    public Student(int age, int id, String name) {
        this.age = age;
        this.id = id;
        this.name = name;
    }

    //copy constructor
    public Student(Student s1) {
        this.id = s1.id;
        this.age = s1.age;
        this.name = s1.name;
    }

    public void sleep(){
        System.out.println("He Sleeps");
    }

    public void Study(){
        System.out.println("He studys in school");
    }

    public void Bunk(){
        System.out.println("He Bunked the class");
    }
}
