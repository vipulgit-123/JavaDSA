package Lt15Maths;

import java.util.Scanner;

public class ArmStrong {


    static boolean isArmstrong(long num){
        long sum =0;
        long temp = num;
        while(temp!=0){
            long rem = temp%10;
            sum = sum + rem*rem*rem;
            temp = temp/10;
        }
        if (num == sum){
            System.out.println("Number is ArmStrong Number : " +num);
            return true;
        }else {
            System.out.println("Number is not ArmStrong Number : " +num);
            return false;
        }
    }
    public static void main(String[] args) {
        Scanner sc  = new Scanner(System.in);
        long num = sc.nextLong();
        System.out.println(isArmstrong(num));
    }
}
