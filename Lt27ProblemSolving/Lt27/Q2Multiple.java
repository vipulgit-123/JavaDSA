package Lt27ProblemSolving.Lt27;

import java.util.Scanner;

/*Multiply each element of array by 10*/
public class Q2Multiple {

    static int[] getMultiply(int arr[]){

        int size = arr.length;
        int newArray [] = new int[size];

        for (int i = 0; i < size; i++) {
            int element  = arr[i];
            int newElement = element *10;
            newArray[i] = newElement;
        }

        return newArray;
    }

    static void main() {
        Scanner sc = new Scanner(System.in);

        int size = sc.nextInt();

        int arr [] = new int[size];

        for (int i = 0; i < size; i++) {
            arr[i]  = sc.nextInt();
        }

        for (int i : arr){
            System.out.print(i+", ");
        }
        System.out.println();

        System.out.println("Final array after multiplication we get");
        for(int i : getMultiply(arr)){
            System.out.print(i+", ");
        }
        System.out.println();
    }
}
