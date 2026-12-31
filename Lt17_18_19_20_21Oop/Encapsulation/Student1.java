package Lt17_18_19_20_21Oop.Encapsulation;

public class Student1 {
    private  int age;
    private  int id;
    private  String name;
    private String gF;

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getgF() {
        return gF;
    }

    public void setgF(String gF) {
        this.gF = gF;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Student1(int age, int id, String name, String gF) {
        this.age = age;
        this.id = id;
        this.name = name;
        this.gF = gF;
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

    private void gFChatting(){
        System.out.println(name+ "Bunking");
    }
}
