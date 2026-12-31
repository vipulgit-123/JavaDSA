package Lt26BitwiseOperator;

public class evenOdd {

    public static void main(String[] args) {
        int n = 12;
/*
        if (n % 2 == 0) {
            System.out.println("Even");
        }else {
            System.out.println("Odd");
        }

 */
        if((n&1)==0) {
            System.out.println("Even");
        }else {
            System.out.println("Odd");
        }
    }
}
