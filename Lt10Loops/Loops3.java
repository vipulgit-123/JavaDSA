package Lt10Loops;

import java.util.Scanner;

//Prints the 10 multiples of n
public class Loops3 {
    public static void main(String[] args) {
        Scanner sc =  new Scanner(System.in);
        int n = sc.nextInt();
        for (int i = 1; i <=10; i++) {
            System.out.println(n*i);
        }
    }
}
