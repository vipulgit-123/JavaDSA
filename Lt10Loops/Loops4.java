package Lt10Loops;

import java.util.Scanner;

//Print Your name 100 times
public class Loops4 {
    public static void main(String[] args) {
        Scanner sc =  new Scanner(System.in);
        String name = sc.nextLine();
        for (int i = 1; i <=10; i++) {
            System.out.println(i+" "+name);
        }
    }
}
