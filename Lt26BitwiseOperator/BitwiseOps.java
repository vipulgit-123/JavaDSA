package Lt26BitwiseOperator;

import java.util.Scanner;

public class BitwiseOps {
    public static void main(String[] args) {
        Scanner sc  = new Scanner(System.in);
/*
        int a = sc.nextInt();
        int b = sc.nextInt();

        System.out.println("Bitwise AND of a&b : "+(a&b));
        System.out.println("Bitwise XOR of a^b : "+(a^b));
        System.out.println("Bitwise OR of a|b : "+(a|b));
        System.out.println("Bitwise NOR of a : "+~a);
        System.out.println("Bitwise NOR of b : "+~b);
 */

       /* int n = 5;
        for (int i = 1; i <=34 ; i++) {
            n=n<<1;
            System.out.println(n);
            System.out.println();
        }
        */

        int n =100;
        for (int i = 1; i <=10 ; i++) {
            n=n>>1;
            System.out.println(n);
            System.out.println();
        }

    }
}
