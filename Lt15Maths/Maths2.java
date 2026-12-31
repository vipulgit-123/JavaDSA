package Lt15Maths;

import java.util.Scanner;

//find GCD of  Number
// Find LCM of the Number
public class Maths2 {

    static int getGCD(int x, int y){
        //gcd(x,y) = gcd(y,x%y) we will stop y=0

        while (y!=0){
            int temp =y;
            y = x%y;
            x = temp;
        }//exit when y==0
        int gcd = x;
        return gcd;
    }

    static int getLCM(int x, int y){
        int gcd = getGCD(x,y);
        int LCM  = (x*y)/gcd;
        return LCM;
    }


    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();
        System.out.println(getGCD(a,b));
        System.out.println(getLCM(a,b));
    }
}
