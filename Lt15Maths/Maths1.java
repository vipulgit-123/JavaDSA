package Lt15Maths;

import java.util.Scanner;

//print digits of a number
public class Maths1 {

    static void printDigits(long digit){
        if (digit == 0) {
            System.out.println("number of digits: 1");
            return;
        }
        // if my num =0 then stop
        int count = 0;
        while(digit!=0){
            digit = digit/10;
            count++;
        }
        System.out.println("number of digits: "+count);
    }

    static void reverseNumber(long digit){
        if (digit == 0) {
            System.out.println(0);
            return;
        }
        while(digit!=0){
            long reverse = digit%10;
            System.out.print(reverse);
            digit = digit/10;
        }
        System.out.println();
    }

    static long sumNumber(long num){
        if (num == 0) {
            return 0;
        }
        long sum =0;
        while (num!=0){
           long rem = num % 10;
           sum = rem + sum;
           num = num /10;
        }
        return sum;
    }

    static long mulNumber(long num){
        if (num == 0) {
            return 0;
        }
        long mul =1;
        while (num!=0){
           long rem = num % 10;
           mul = rem * mul;
           num = num /10;
        }
        return mul;
    }

    static long numberReverse(long num){
        if (num == 0) {
            System.out.println(0);
            return num;
        }
        long reverse =0;
        while (num!=0){
             long rem = num%10;
             reverse = (reverse*10) + rem;
                num = num/10;
        }
        return reverse;
    }

    static boolean isPalindrome(long num){
        long originalNumber = num;
        long reverseNumber = numberReverse(num);
        if (originalNumber == reverseNumber){
            System.out.print("Number is Palindrome ");
            return true;
        }else {
            System.out.print("Number is Not Palindrome ");
            return false;
        }
    }
    static boolean isPrime(long num){
        for (int i = 2; i <= num-1 ; i++) {
            if(num%i == 0){
                System.out.print("Number is Not the prime ");
                return false;
            }
        }
        System.out.print("Number is the prime ");
        return true;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        long num = sc.nextLong();;
       printDigits(num);
        System.out.print("reverse the number "+num+" : ");
       reverseNumber(num);
       long sum = sumNumber(num);
        System.out.println("Sum of the number "+num+": "+sum);
        System.out.println("number Reverse "+num+" : "+numberReverse(num));
        System.out.println("The number "+num+" : " +isPalindrome(num));
        System.out.println("The number "+num+" : " +isPrime(num));

    }

}
