package Lt17_18_19_20_21Oop.Inheritance;

public class Vechile {

    public String name;
    public String model;
    public int noOfTyres ;

    Vechile(){

    }

    public Vechile(String model, String name, int noOfTyres) {
        this.model = model;
        this.name = name;
        this.noOfTyres = noOfTyres;
    }

    void startEngine(){
        System.out.println("Engine is starting : "+name+", "+model);
    }

    void stopEngine(){
        System.out.println("Engine is stoping : "+name+", "+model);
    }
}
