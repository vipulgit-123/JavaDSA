package Lt17_18_19_20_21Oop.Inheritance;

public class car extends Vechile{
   public int noOfDoors;

   public String transmissionType;

    public car(String model, String name, int noOfTyres, int noOfDoors, String transmissionType) {
        super(model, name, noOfTyres);
//        super.model = model;
        this.noOfDoors = noOfDoors;

        this.transmissionType = transmissionType;

//        super.startEngine();
//        super.stopEngine();
    }

    public void startAC(){
        System.out.println("AC started of : "+name);
    }
}
