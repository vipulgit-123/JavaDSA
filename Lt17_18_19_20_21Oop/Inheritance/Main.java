package Lt17_18_19_20_21Oop.Inheritance;

public class Main {

    public static void main(String[] args) {
        car car = new car("800","Maruti",4,4,"Automatic");
        car.startEngine();
        car.startAC();
        car.stopEngine();
        bike bike = new bike("2018","Royal Enfield",2,"Long-raised","Automatic");
        bike.startEngine();
        bike.wheelie();
        bike.stopEngine();
        truck truck = new truck("2021","Ashok Benz",8,"BIG",8);
        truck.startEngine();
        truck.speed();
        truck.stopEngine();
    }
}
