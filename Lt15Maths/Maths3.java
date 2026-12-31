package Lt15Maths;

import java.util.Scanner;

//checking the number from 1 to N - number are prime Number
public class Maths3 {

    static boolean isPrime(int num){
        if (num <= 1) {
            return false;
        }
        for (int i = 2; i*i<= num; i++) {
            if (num%i == 0){
                return false;
            }
        }
        return true;
    }

    static void isAllPrime(int n){
        // we are checking the number from 1 to n
        // we know that 1 is not the prime number so we start out count from 2.
        int count =0;
        for (int num = 2; num<=n; num++){
            boolean primeNumbers = isPrime(num);
            if(primeNumbers){
                System.out.print(num+",");
                count++;
            }
        }System.out.println();
        System.out.println(count);
    }
    public static void main(String[] args) {
        Scanner sc =  new Scanner(System.in);
        System.out.println("Finding the Prime Number to N...");
        int num =  sc.nextInt();
        isAllPrime(num);
    }
}
