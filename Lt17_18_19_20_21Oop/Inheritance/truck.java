package Lt17_18_19_20_21Oop.Inheritance;

public class truck extends Vechile{

    public int seats;
    public String bodySize;

    public truck(String model, String name, int noOfTyres, String bodySize, int seats) {
        super(model, name, noOfTyres);
        this.bodySize = bodySize;
        this.seats = seats;
    }

    public void speed(){
        System.out.println("Moving At 70 kmph : "+name);
    }
}
