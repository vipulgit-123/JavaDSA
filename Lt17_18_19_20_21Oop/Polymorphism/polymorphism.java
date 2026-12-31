package Lt17_18_19_20_21Oop.Polymorphism;

public class polymorphism {


    public static void main(String[] args) {
//    calculator cal = new calculator();
//        System.out.println(cal.add(1,2));
//        System.out.println(cal.add((float) 1.1, (float) 2.2));
//        System.out.println(cal.add(1,2,3));
//        System.out.println(cal.add(1,2,3,4));

//        Shape shape = new Shape();
        Circle circle = new Circle();
        Rectangle rectangle = new Rectangle();
        circle.draw();
        rectangle.draw();

        drawingStuff(circle);
        drawingStuff(rectangle);
    }

    public static void drawingStuff(Shape s){
        System.out.println("By making drawing stuff function");
        s.draw();
    }
}
