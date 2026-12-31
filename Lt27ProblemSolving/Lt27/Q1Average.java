package Lt27ProblemSolving.Lt27;

import java.util.Scanner;

//Find the average of the array elements
public class Q1Average {

    static double getAverage(int [] arr){
        double sum =0;

        for(int i: arr){
            sum +=i;
        }

        int size = arr.length;

        double average = sum/size;
        return average;
    }
    static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.println("Size of an array");
        int size = sc.nextInt();
        int arr[] = new int[size];

        for (int i = 0; i < size ; i++) {
            arr[i] = sc.nextInt();
        }

        for (int value : arr) {
            System.out.print(value + " ");
        }
        System.out.println();

        System.out.println("the average of the array elements : "+getAverage(arr));
    }
}
