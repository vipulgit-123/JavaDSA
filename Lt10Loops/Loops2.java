package Lt10Loops;

import java.util.Scanner;

//Prints counting from n to 1
public class Loops2 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        for (int i = 0; i <n; i++) {
            System.out.println(n-i);
        }
    }
}
