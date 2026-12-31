package Lt10Loops;

import java.util.Scanner;

//Prints counting from 1 to n
public class Loops1 {
    public static void main(String[] args) {
        Scanner sc =  new Scanner(System.in);
        int n = sc.nextInt();
        for (int i = 1; i <=n; i++) {
            System.out.println(i);
        }
    }

}
