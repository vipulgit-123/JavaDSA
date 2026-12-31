package Lt15Maths;

//convert a number to the binary
public class Example1 {
    public static void main(String[] args) {
        int n = 9;
        int n1 = n;
        String binary ="";

        while(n>0){
            int rem = n%2;
            binary = rem + binary;
            n= n/2;
        }
        System.out.println(binary);

        String binary1 = Integer.toBinaryString(n1);
        System.out.println(binary1);
    }
}
