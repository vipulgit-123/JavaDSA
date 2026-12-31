package Lt17_18_19_20_21Oop.Inheritance;

public class bike extends Vechile{

    public String handleBarStyle;
    public String suspensionType;

    public bike(String model, String name, int noOfTyres, String handleBarStyle, String suspensionType) {
        super(model, name, noOfTyres);
        this.handleBarStyle = handleBarStyle;
        this.suspensionType = suspensionType;
    }

    public void wheelie(){
        System.out.println("MotorCycle is doing Wheeliee!...");
    }
}
