package JAVA.O2Wildcards;

class Dog extends Animal{
    @Override
    public void eat(){
        System.out.println("Dog Eats");
    }
    @Override
    void walk(){
        System.out.println("Dog walks");
    }

    void barks(){
        System.out.println("Dog barks");
    }
}
